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

// [START dataplex_v1_dataplexservice_lakeactions_list]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
	"google.golang.org/api/iterator"
)

// listLakeActions lists actions for a Dataplex lake.
func listLakeActions(ctx context.Context, w io.Writer, locationID string, projectID string, lakeID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/lakes/%s", projectID, locationID, lakeID)

	client, err := dataplex.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.ListLakeActionsRequest{
		Parent: parent,
	}

	it := client.ListLakeActions(ctx, req)
	count := 0
	for {
		action, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListLakeActions iteration failed: %w", err)
		}
		fmt.Fprintf(w, "Action: %s (Issue: %s)\n", action.GetName(), action.GetIssue())
		count++
	}
	if count == 0 {
		fmt.Fprintf(w, "No actions found for lake %s.\n", lakeID)
	}

	return nil
}

// [END dataplex_v1_dataplexservice_lakeactions_list]