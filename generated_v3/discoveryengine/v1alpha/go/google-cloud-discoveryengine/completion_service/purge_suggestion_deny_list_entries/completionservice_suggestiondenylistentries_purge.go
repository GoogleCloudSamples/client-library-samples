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

// [START discoveryengine_v1alpha_completionservice_purge_suggestion_deny_list_entries]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// purgeSuggestionDenyListEntries purges all suggestion deny list entries from a data store.
func purgeSuggestionDenyListEntries(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataStores/%s", projectID, locationID, collectionID, dataStoreID)

	client, err := discoveryengine.NewCompletionClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCompletionClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.PurgeSuggestionDenyListEntriesRequest{
		Parent: parent,
	}

	op, err := client.PurgeSuggestionDenyListEntries(ctx, req)
	if err != nil {
		return fmt.Errorf("PurgeSuggestionDenyListEntries: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Purged %d suggestion deny list entries.\n", resp.GetPurgeCount())
	return nil
}

// [END discoveryengine_v1alpha_completionservice_purge_suggestion_deny_list_entries]
