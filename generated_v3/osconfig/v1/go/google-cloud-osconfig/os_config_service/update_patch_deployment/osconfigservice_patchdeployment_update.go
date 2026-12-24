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

// [START osconfig_v1_osconfigservice_patchdeployment_update]

import (
	"context"
	"fmt"
	"io"

	osconfig "cloud.google.com/go/osconfig/apiv1"
	"cloud.google.com/go/osconfig/apiv1/osconfigpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updatePatchDeployment updates the description of an existing patch deployment.
func updatePatchDeployment(ctx context.Context, w io.Writer, projectID string, patchDeploymentID string) error {
	client, err := osconfig.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	// Retrieve the existing patch deployment to preserve required fields like instance_filter and schedule.
	name := fmt.Sprintf("projects/%s/patchDeployments/%s", projectID, patchDeploymentID)
	patchDeployment, err := client.GetPatchDeployment(ctx, &osconfigpb.GetPatchDeploymentRequest{
		Name: name,
	})
	if err != nil {
		return fmt.Errorf("getting patch deployment %q in project %q: %w", patchDeploymentID, projectID, err)
	}

	patchDeployment.Description = "Updated patch deployment description"
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &osconfigpb.UpdatePatchDeploymentRequest{
		PatchDeployment: patchDeployment,
		UpdateMask:      updateMask,
	}

	resp, err := client.UpdatePatchDeployment(ctx, req)
	if err != nil {
		return fmt.Errorf("updating patch deployment %q in project %q: %w", patchDeploymentID, projectID, err)
	}

	fmt.Fprintf(w, "Updated patch deployment: %s\n", resp.GetName())
	return nil
}

// [END osconfig_v1_osconfigservice_patchdeployment_update]