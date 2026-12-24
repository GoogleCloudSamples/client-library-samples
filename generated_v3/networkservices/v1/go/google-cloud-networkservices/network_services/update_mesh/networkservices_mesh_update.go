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

// [START networkservices_v1_networkservices_mesh_update]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	"cloud.google.com/go/networkservices/apiv1/networkservicespb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateMesh updates the description of an existing Mesh resource.
func updateMesh(ctx context.Context, w io.Writer, projectID string, locationID string, meshID string) error {
	meshName := fmt.Sprintf("projects/%s/locations/%s/meshes/%s", projectID, locationID, meshID)

	mesh := &networkservicespb.Mesh{
		Name:        meshName,
		Description: "Updated mesh description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := networkservices.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.UpdateMeshRequest{
		UpdateMask: updateMask,
		Mesh:       mesh,
	}

	op, err := client.UpdateMesh(ctx, req)
	if err != nil {
		return fmt.Errorf("updating mesh %q in location %q in project %q: %w", meshID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for mesh %q update in location %q in project %q: %w", meshID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated mesh: %s\n", resp.GetName())
	return nil
}

// [END networkservices_v1_networkservices_mesh_update]