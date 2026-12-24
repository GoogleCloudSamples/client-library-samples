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

// [START networksecurity_v1_mirroring_mirroringdeployment_update]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	"cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateMirroringDeployment updates an existing mirroring deployment.
func updateMirroringDeployment(ctx context.Context, w io.Writer, projectID string, locationID string, mirroringDeploymentID string) error {
	mirroringDeployment := &networksecuritypb.MirroringDeployment{
		Name:        fmt.Sprintf("projects/%s/locations/%s/mirroringDeployments/%s", projectID, locationID, mirroringDeploymentID),
		Description: "Updated mirroring deployment description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := networksecurity.NewMirroringClient(ctx)
	if err != nil {
		return fmt.Errorf("NewMirroringClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.UpdateMirroringDeploymentRequest{
		UpdateMask:          updateMask,
		MirroringDeployment: mirroringDeployment,
	}

	op, err := client.UpdateMirroringDeployment(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateMirroringDeployment failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated mirroring deployment: %s\n", resp.GetName())
	return nil
}

// [END networksecurity_v1_mirroring_mirroringdeployment_update]