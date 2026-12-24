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

// [START monitoring_v2_groupservice_group_update]

import (
	"context"
	"fmt"
	"io"

	monitoring "cloud.google.com/go/monitoring/apiv3/v2"
	"cloud.google.com/go/monitoring/apiv3/v2/monitoringpb"
)

// updateGroup updates the display name of an existing Cloud Monitoring group.
func updateGroup(ctx context.Context, w io.Writer, projectID string, groupID string) error {
	client, err := monitoring.NewGroupClient(ctx)
	if err != nil {
		return fmt.Errorf("creating GroupClient: %w", err)
	}
	defer client.Close()

	groupName := fmt.Sprintf("projects/%s/groups/%s", projectID, groupID)
	getReq := &monitoringpb.GetGroupRequest{
		Name: groupName,
	}

	group, err := client.GetGroup(ctx, getReq)
	if err != nil {
		return fmt.Errorf("getting group %q in project %q: %w", groupID, projectID, err)
	}

	group.Name = groupName
	group.DisplayName = "Updated Group Name"

	updateReq := &monitoringpb.UpdateGroupRequest{
		Group: group,
	}

	updatedGroup, err := client.UpdateGroup(ctx, updateReq)
	if err != nil {
		return fmt.Errorf("updating group %q in project %q: %w", groupID, projectID, err)
	}

	fmt.Fprintf(w, "Updated group: %s (%s)\n", updatedGroup.GetName(), updatedGroup.GetDisplayName())
	return nil
}

// [END monitoring_v2_groupservice_group_update]