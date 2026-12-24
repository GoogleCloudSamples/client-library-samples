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

// [START networksecurity_v1_mirroring_mirroringendpointgroupassociation_get]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// getMirroringEndpointGroupAssociation gets a mirroring endpoint group association by its identifier.
func getMirroringEndpointGroupAssociation(ctx context.Context, w io.Writer, projectID string, locationID string, mirroringEndpointGroupAssociationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/mirroringEndpointGroupAssociations/%s", projectID, locationID, mirroringEndpointGroupAssociationID)

	client, err := networksecurity.NewMirroringClient(ctx)
	if err != nil {
		return fmt.Errorf("NewMirroringClient: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.GetMirroringEndpointGroupAssociationRequest{
		Name: name,
	}

	resp, err := client.GetMirroringEndpointGroupAssociation(ctx, req)
	if err != nil {
		return fmt.Errorf("GetMirroringEndpointGroupAssociation: %w", err)
	}

	fmt.Fprintf(w, "Retrieved mirroring endpoint group association: %s\n", resp.GetName())

	return nil
}

// [END networksecurity_v1_mirroring_mirroringendpointgroupassociation_get]