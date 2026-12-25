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

// [START osconfig_v1alpha_osconfigzonalservice_ospolicyassignment_update]

import (
	"context"
	"fmt"
	"io"
	"time"

	longrunningpb "cloud.google.com/go/longrunning/autogen/longrunningpb"
	osconfig "cloud.google.com/go/osconfig/apiv1alpha"
	osconfigpb "cloud.google.com/go/osconfig/apiv1alpha/osconfigpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateOsPolicyAssignment updates an existing OS policy assignment.
func updateOsPolicyAssignment(ctx context.Context, w io.Writer, projectID string, locationID string, osPolicyAssignmentID string) error {
	osPolicyAssignment := &osconfigpb.OSPolicyAssignment{
		Name:        fmt.Sprintf("projects/%s/locations/%s/osPolicyAssignments/%s", projectID, locationID, osPolicyAssignmentID),
		Description: "Updated description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := osconfig.NewOsConfigZonalClient(ctx)
	if err != nil {
		return fmt.Errorf("NewOsConfigZonalClient failed: %w", err)
	}
	defer client.Close()

	req := &osconfigpb.UpdateOSPolicyAssignmentRequest{
		OsPolicyAssignment: osPolicyAssignment,
		UpdateMask:         updateMask,
	}

	op, err := client.UpdateOSPolicyAssignment(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateOSPolicyAssignment failed: %w", err)
	}

	// Poll the operation directly to avoid a backend v1/v1alpha Any type mismatch in op.Wait.
	for {
		lro, err := client.LROClient.GetOperation(ctx, &longrunningpb.GetOperationRequest{
			Name: op.Name(),
		})
		if err != nil {
			return fmt.Errorf("GetOperation failed: %w", err)
		}
		if lro.GetDone() {
			if lroErr := lro.GetError(); lroErr != nil {
				return fmt.Errorf("UpdateOSPolicyAssignment operation failed: %s", lroErr.GetMessage())
			}
			break
		}
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(5 * time.Second):
		}
	}

	resp, err := client.GetOSPolicyAssignment(ctx, &osconfigpb.GetOSPolicyAssignmentRequest{
		Name: osPolicyAssignment.GetName(),
	})
	if err != nil {
		return fmt.Errorf("GetOSPolicyAssignment failed: %w", err)
	}

	fmt.Fprintf(w, "Updated OS policy assignment: %s\n", resp.GetName())
	fmt.Fprintf(w, "Description: %s\n", resp.GetDescription())
	return nil
}

// [END osconfig_v1alpha_osconfigzonalservice_ospolicyassignment_update]