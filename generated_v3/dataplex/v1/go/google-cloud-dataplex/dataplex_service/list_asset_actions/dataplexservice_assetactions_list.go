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

// [START dataplex_v1_dataplexservice_assetactions_list]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
	"google.golang.org/api/iterator"
)

// listAssetActions lists the actions for a Dataplex asset.
func listAssetActions(ctx context.Context, w io.Writer, locationID string, lakeID string, zoneID string, assetID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/lakes/%s/zones/%s/assets/%s", projectID, locationID, lakeID, zoneID, assetID)

	client, err := dataplex.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.ListAssetActionsRequest{
		Parent: parent,
	}

	count := 0
	it := client.ListAssetActions(ctx, req)
	for {
		action, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListAssetActions: %w", err)
		}
		count++
		fmt.Fprintf(w, "Action: %s, Category: %s, Issue: %s\n", action.GetName(), action.GetCategory(), action.GetIssue())
	}
	if count == 0 {
		fmt.Fprintf(w, "No actions found for asset %s.\n", parent)
	}

	return nil
}

// [END dataplex_v1_dataplexservice_assetactions_list]