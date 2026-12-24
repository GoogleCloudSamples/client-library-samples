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

// [START osconfig_v1_osconfigzonalservice_ospolicyassignment_update]

import (
	"context"
	"fmt"
	"io"
	"strings"
	"time"

	osconfig "cloud.google.com/go/osconfig/apiv1"
	osconfigpb "cloud.google.com/go/osconfig/apiv1/osconfigpb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateOsPolicyAssignment updates an existing OS policy assignment in a zone.
func updateOsPolicyAssignment(ctx context.Context, w io.Writer, projectID string, locationID string, osPolicyAssignmentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/osPolicyAssignments/%s", projectID, locationID, osPolicyAssignmentID)
	osPolicyAssignment := &osconfigpb.OSPolicyAssignment{
		Name:        name,
		Description: "Updated OS policy assignment description",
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

	// Wait for any prior in-progress rollout to conclude before submitting the update.
	const maxRetries = 12
	var op *osconfig.UpdateOSPolicyAssignmentOperation
	for attempt := 0; attempt < maxRetries; attempt++ {
		op, err = client.UpdateOSPolicyAssignment(ctx, req)
		if err == nil {
			break
		}
		if status.Code(err) == codes.FailedPrecondition && strings.Contains(err.Error(), "rollout is currently in progress") {
			select {
			case <-ctx.Done():
				return fmt.Errorf("context canceled waiting for prior rollout: %w", ctx.Err())
			case <-time.After(5 * time.Second):
				continue
			}
		}
		return fmt.Errorf("UpdateOSPolicyAssignment failed: %w", err)
	}
	if err != nil {
		return fmt.Errorf("UpdateOSPolicyAssignment failed after %d attempts: %w", maxRetries, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for assignment update operation failed: %w", err)
	}

	fmt.Fprintf(w, "Updated OS policy assignment: %s\n", resp.GetName())
	return nil
}

// [END osconfig_v1_osconfigzonalservice_ospolicyassignment_update]
