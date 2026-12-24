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

// [START discoveryengine_v1_completionservice_import_suggestion_deny_list_entries]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
)

// importSuggestionDenyListEntries imports entries to block from autocomplete suggestions.
func importSuggestionDenyListEntries(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataStores/%s", projectID, locationID, collectionID, dataStoreID)
	inlineSource := &discoveryenginepb.ImportSuggestionDenyListEntriesRequest_InlineSource{
		Entries: []*discoveryenginepb.SuggestionDenyListEntry{
			{
				BlockPhrase:   "example-block-phrase",
				MatchOperator: discoveryenginepb.SuggestionDenyListEntry_EXACT_MATCH,
			},
		},
	}

	client, err := discoveryengine.NewCompletionClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCompletionClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ImportSuggestionDenyListEntriesRequest{
		Parent: parent,
		Source: &discoveryenginepb.ImportSuggestionDenyListEntriesRequest_InlineSource_{
			InlineSource: inlineSource,
		},
	}

	op, err := client.ImportSuggestionDenyListEntries(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportSuggestionDenyListEntries: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Imported entries count: %d\n", resp.GetImportedEntriesCount())
	fmt.Fprintf(w, "Rejected entries count: %d\n", resp.GetFailedEntriesCount())

	return nil
}

// [END discoveryengine_v1_completionservice_import_suggestion_deny_list_entries]