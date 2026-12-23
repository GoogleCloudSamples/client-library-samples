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

// [START infra-manager_v1_config_deploymentgroup_update]

import (
	"context"
	"fmt"
	"io"

	config "cloud.google.com/go/config/apiv1"
	"cloud.google.com/go/config/apiv1/configpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateDeploymentGroup updates labels on an existing deployment group.
func updateDeploymentGroup(ctx context.Context, w io.Writer, projectID string, locationID string, deploymentGroupID string) error {
	deploymentGroup := &configpb.DeploymentGroup{
		Name: fmt.Sprintf("projects/%s/locations/%s/deploymentGroups/%s", projectID, locationID, deploymentGroupID),
		Labels: map[string]string{
			"env": "sample",
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"labels"},
	}

	client, err := config.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating config client: %w", err)
	}
	defer client.Close()

	req := &configpb.UpdateDeploymentGroupRequest{
		DeploymentGroup: deploymentGroup,
		UpdateMask:      updateMask,
	}

	op, err := client.UpdateDeploymentGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("updating deployment group %q in project %q, location %q: %w", deploymentGroupID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for deployment group %q update in project %q, location %q: %w", deploymentGroupID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated deployment group: %s\n", resp.GetName())
	return nil
}

// [END infra-manager_v1_config_deploymentgroup_update]