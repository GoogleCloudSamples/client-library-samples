// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START networksecurity_v1_intercept_interceptdeploymentgroup_delete]

import (
	"context"
	"fmt"
	"io"
	"strings"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
	"google.golang.org/api/iterator"
)

// deleteInterceptDeploymentGroup deletes an intercept deployment group resource.
func deleteInterceptDeploymentGroup(ctx context.Context, w io.Writer, projectID string, locationID string, interceptDeploymentGroupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/interceptDeploymentGroups/%s", projectID, locationID, interceptDeploymentGroupID)
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := networksecurity.NewInterceptClient(ctx)
	if err != nil {
		return fmt.Errorf("NewInterceptClient failed: %w", err)
	}
	defer client.Close()

	// Clean up connected endpoint groups before deleting the deployment group.
	egIt := client.ListInterceptEndpointGroups(ctx, &networksecuritypb.ListInterceptEndpointGroupsRequest{
		Parent: parent,
	})
	var egNames []string
	for {
		eg, err := egIt.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListInterceptEndpointGroups failed: %w", err)
		}
		if strings.HasSuffix(eg.GetInterceptDeploymentGroup(), "/interceptDeploymentGroups/"+interceptDeploymentGroupID) {
			egNames = append(egNames, eg.GetName())
		}
	}

	if len(egNames) > 0 {
		// Clean up any endpoint group associations referencing the endpoint groups to be deleted.
		assocIt := client.ListInterceptEndpointGroupAssociations(ctx, &networksecuritypb.ListInterceptEndpointGroupAssociationsRequest{
			Parent: parent,
		})
		var assocOps []*networksecurity.DeleteInterceptEndpointGroupAssociationOperation
		for {
			assoc, err := assocIt.Next()
			if err == iterator.Done {
				break
			}
			if err != nil {
				return fmt.Errorf("ListInterceptEndpointGroupAssociations failed: %w", err)
			}
			for _, egName := range egNames {
				egID := egName[strings.LastIndex(egName, "/")+1:]
				if strings.HasSuffix(assoc.GetInterceptEndpointGroup(), "/interceptEndpointGroups/"+egID) {
					op, err := client.DeleteInterceptEndpointGroupAssociation(ctx, &networksecuritypb.DeleteInterceptEndpointGroupAssociationRequest{
						Name: assoc.GetName(),
					})
					if err != nil {
						return fmt.Errorf("DeleteInterceptEndpointGroupAssociation failed: %w", err)
					}
					assocOps = append(assocOps, op)
					break
				}
			}
		}
		for _, op := range assocOps {
			if err := op.Wait(ctx); err != nil {
				return fmt.Errorf("Wait for DeleteInterceptEndpointGroupAssociation failed: %w", err)
			}
		}

		var egOps []*networksecurity.DeleteInterceptEndpointGroupOperation
		for _, egName := range egNames {
			op, err := client.DeleteInterceptEndpointGroup(ctx, &networksecuritypb.DeleteInterceptEndpointGroupRequest{
				Name: egName,
			})
			if err != nil {
				return fmt.Errorf("DeleteInterceptEndpointGroup failed: %w", err)
			}
			egOps = append(egOps, op)
		}
		for _, op := range egOps {
			if err := op.Wait(ctx); err != nil {
				return fmt.Errorf("Wait for DeleteInterceptEndpointGroup failed: %w", err)
			}
		}
	}

	// Clean up any deployments under this deployment group.
	dIt := client.ListInterceptDeployments(ctx, &networksecuritypb.ListInterceptDeploymentsRequest{
		Parent: fmt.Sprintf("projects/%s/locations/-", projectID),
	})
	var dOps []*networksecurity.DeleteInterceptDeploymentOperation
	for {
		d, err := dIt.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListInterceptDeployments failed: %w", err)
		}
		if !strings.HasSuffix(d.GetInterceptDeploymentGroup(), "/interceptDeploymentGroups/"+interceptDeploymentGroupID) {
			continue
		}
		op, err := client.DeleteInterceptDeployment(ctx, &networksecuritypb.DeleteInterceptDeploymentRequest{
			Name: d.GetName(),
		})
		if err != nil {
			return fmt.Errorf("DeleteInterceptDeployment failed: %w", err)
		}
		dOps = append(dOps, op)
	}
	for _, op := range dOps {
		if err := op.Wait(ctx); err != nil {
			return fmt.Errorf("Wait for DeleteInterceptDeployment failed: %w", err)
		}
	}

	req := &networksecuritypb.DeleteInterceptDeploymentGroupRequest{
		Name: name,
	}

	op, err := client.DeleteInterceptDeploymentGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteInterceptDeploymentGroup failed: %w", err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted intercept deployment group: %s\n", name)
	return nil
}

// [END networksecurity_v1_intercept_interceptdeploymentgroup_delete]