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

// [START discoveryengine_v1beta_completionservice_advanced_complete_query]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	"cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
)

// advancedCompleteQuery retrieves query suggestions using the AdvancedCompleteQuery method.
func advancedCompleteQuery(ctx context.Context, w io.Writer, projectID string, dataStoreID string, locationID string) error {
	query := "goog"
	completionConfig := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/completionConfig", projectID, locationID, dataStoreID)

	client, err := discoveryengine.NewCompletionClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCompletionClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.AdvancedCompleteQueryRequest{
		CompletionConfig: completionConfig,
		Query:            query,
	}

	resp, err := client.AdvancedCompleteQuery(ctx, req)
	if err != nil {
		return fmt.Errorf("AdvancedCompleteQuery failed: %w", err)
	}

	fmt.Fprintf(w, "Suggestions for query %q:\n", query)
	for _, suggestion := range resp.GetQuerySuggestions() {
		fmt.Fprintf(w, "- %s\n", suggestion.GetSuggestion())
	}

	return nil
}

// [END discoveryengine_v1beta_completionservice_advanced_complete_query]
