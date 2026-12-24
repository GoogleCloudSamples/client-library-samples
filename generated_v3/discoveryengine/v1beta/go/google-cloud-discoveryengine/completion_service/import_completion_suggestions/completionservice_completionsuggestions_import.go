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

// [START discoveryengine_v1beta_completionservice_import_completion_suggestions]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	"cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
)

// importCompletionSuggestions imports completion suggestions from BigQuery into a data store.
func importCompletionSuggestions(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string, datasetID string, tableID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataStores/%s", projectID, locationID, collectionID, dataStoreID)
	bigQuerySource := &discoveryenginepb.BigQuerySource{
		ProjectId: projectID,
		DatasetId: datasetID,
		TableId:   tableID,
	}

	client, err := discoveryengine.NewCompletionClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCompletionClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ImportCompletionSuggestionsRequest{
		Parent: parent,
		Source: &discoveryenginepb.ImportCompletionSuggestionsRequest_BigquerySource{
			BigquerySource: bigQuerySource,
		},
	}

	op, err := client.ImportCompletionSuggestions(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportCompletionSuggestions failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Imported completion suggestions: %v\n", resp)
	return nil
}

// [END discoveryengine_v1beta_completionservice_import_completion_suggestions]