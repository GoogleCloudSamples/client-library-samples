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

// [START networksecurity_v1_mirroring_mirroringendpointgroupassociation_create]

import (
	"context"
	"fmt"
	"io"
	"strings"
	"time"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// createMirroringEndpointGroupAssociation creates a new association between a VPC network and a Mirroring Endpoint Group.
func createMirroringEndpointGroupAssociation(ctx context.Context, w io.Writer, projectID string, locationID string, mirroringEndpointGroupAssociationID string, mirroringEndpointGroupID string, networkID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	mirroringEndpointGroup := mirroringEndpointGroupID
	if !strings.HasPrefix(mirroringEndpointGroupID, "projects/") {
		mirroringEndpointGroup = fmt.Sprintf("projects/%s/locations/%s/mirroringEndpointGroups/%s", projectID, locationID, mirroringEndpointGroupID)
	}

	network := networkID
	if !strings.HasPrefix(networkID, "projects/") {
		network = fmt.Sprintf("projects/%s/global/networks/%s", projectID, networkID)
	}

	mirroringEndpointGroupAssociation := &networksecuritypb.MirroringEndpointGroupAssociation{
		Network:                network,
		MirroringEndpointGroup: mirroringEndpointGroup,
	}

	client, err := networksecurity.NewMirroringClient(ctx)
	if err != nil {
		return fmt.Errorf("NewMirroringClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.CreateMirroringEndpointGroupAssociationRequest{
		Parent:                              parent,
		MirroringEndpointGroupAssociationId: mirroringEndpointGroupAssociationID,
		MirroringEndpointGroupAssociation:   mirroringEndpointGroupAssociation,
	}

	// Retry creation if the endpoint group is not yet discoverable due to replication delay.
	var op *networksecurity.CreateMirroringEndpointGroupAssociationOperation
	for attempts := 0; attempts < 12; attempts++ {
		op, err = client.CreateMirroringEndpointGroupAssociation(ctx, req)
		if err == nil {
			break
		}
		if strings.Contains(err.Error(), "not found") && attempts < 11 {
			select {
			case <-ctx.Done():
				return ctx.Err()
			case <-time.After(5 * time.Second):
			}
			continue
		}
		return fmt.Errorf("CreateMirroringEndpointGroupAssociation failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for operation failed: %w", err)
	}

	fmt.Fprintf(w, "Created Mirroring Endpoint Group Association: %s\n", resp.GetName())
	return nil
}

// [END networksecurity_v1_mirroring_mirroringendpointgroupassociation_create]