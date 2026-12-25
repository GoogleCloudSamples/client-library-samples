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

// [START discoveryengine_v1beta_completionservice_purge_suggestion_deny_list_entries]

import (
	"context"
	"fmt"
	"io"
	"time"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/api/option"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// purgeSuggestionDenyListEntries purges suggestion deny list entries from a data store.
func purgeSuggestionDenyListEntries(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string) error {
	if locationID == "" {
		locationID = "global"
	}
	if collectionID == "" {
		collectionID = "default_collection"
	}

	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataStores/%s", projectID, locationID, collectionID, dataStoreID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-discoveryengine.googleapis.com:443", locationID)))
	}

	client, err := discoveryengine.NewCompletionClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewCompletionClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.PurgeSuggestionDenyListEntriesRequest{
		Parent: parent,
	}

	// Retry on NotFound to allow newly provisioned data stores time to propagate.
	var op *discoveryengine.PurgeSuggestionDenyListEntriesOperation
	for attempt := 0; attempt < 10; attempt++ {
		op, err = client.PurgeSuggestionDenyListEntries(ctx, req)
		if err == nil {
			break
		}
		if status.Code(err) == codes.NotFound && attempt < 9 {
			select {
			case <-ctx.Done():
				return ctx.Err()
			case <-time.After(3 * time.Second):
			}
			continue
		}
		return fmt.Errorf("PurgeSuggestionDenyListEntries failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Purged %d suggestion deny list entries.\n", resp.GetPurgeCount())

	return nil
}

// [END discoveryengine_v1beta_completionservice_purge_suggestion_deny_list_entries]