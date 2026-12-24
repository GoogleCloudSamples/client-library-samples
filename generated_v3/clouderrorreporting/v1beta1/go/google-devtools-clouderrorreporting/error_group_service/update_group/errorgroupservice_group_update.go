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

// [START clouderrorreporting_v1beta1_errorgroupservice_group_update]

import (
	"context"
	"fmt"
	"io"

	clouderrorreporting "cloud.google.com/go/errorreporting/apiv1beta1"
	clouderrorreportingpb "cloud.google.com/go/errorreporting/apiv1beta1/errorreportingpb"
)

// updateGroup updates an existing error group's resolution status.
func updateGroup(ctx context.Context, w io.Writer, projectID string, groupID string) error {
	client, err := clouderrorreporting.NewErrorGroupClient(ctx)
	if err != nil {
		return fmt.Errorf("NewErrorGroupClient: %w", err)
	}
	defer client.Close()

	groupName := fmt.Sprintf("projects/%s/groups/%s", projectID, groupID)

	// Fetch the existing group first because UpdateGroup replaces all fields.
	group, err := client.GetGroup(ctx, &clouderrorreportingpb.GetGroupRequest{
		GroupName: groupName,
	})
	if err != nil {
		return fmt.Errorf("GetGroup: %w", err)
	}

	// Update the resolution status while preserving other fields.
	group.ResolutionStatus = clouderrorreportingpb.ResolutionStatus_ACKNOWLEDGED

	req := &clouderrorreportingpb.UpdateGroupRequest{
		Group: group,
	}

	updatedGroup, err := client.UpdateGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateGroup: %w", err)
	}

	fmt.Fprintf(w, "Updated error group %s with resolution status: %s\n", updatedGroup.GetName(), updatedGroup.GetResolutionStatus())
	return nil
}

// [END clouderrorreporting_v1beta1_errorgroupservice_group_update]