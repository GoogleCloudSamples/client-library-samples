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

// [START monitoring_v2_groupservice_groupmembers_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	monitoring "cloud.google.com/go/monitoring/apiv3/v2"
	"cloud.google.com/go/monitoring/apiv3/v2/monitoringpb"
	"google.golang.org/api/iterator"
)

// listGroupMembers lists monitored resources that belong to the specified group.
func listGroupMembers(ctx context.Context, w io.Writer, groupID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/groups/%s", projectID, groupID)

	client, err := monitoring.NewGroupClient(ctx)
	if err != nil {
		return fmt.Errorf("creating GroupClient: %w", err)
	}
	defer client.Close()

	req := &monitoringpb.ListGroupMembersRequest{
		Name: name,
	}

	it := client.ListGroupMembers(ctx, req)
	for {
		member, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing members for group %q in project %q: %w", groupID, projectID, err)
		}
		fmt.Fprintf(w, "Monitored resource: %s\n", member.GetType())
	}

	return nil
}

// [END monitoring_v2_groupservice_groupmembers_list]