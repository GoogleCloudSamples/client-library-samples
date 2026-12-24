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

// [START retail_v2alpha_completionservice_complete_query]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// completeQuery retrieves query completion suggestions for a given search prefix.
func completeQuery(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string) error {
	catalog := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)
	query := "appl"

	client, err := retail.NewCompletionClient(ctx)
	if err != nil {
		return fmt.Errorf("creating completion client: %w", err)
	}
	defer client.Close()

	req := &retailpb.CompleteQueryRequest{
		Catalog:   catalog,
		Query:     query,
		VisitorId: "example-visitor-id",
	}

	resp, err := client.CompleteQuery(ctx, req)
	if err != nil {
		return fmt.Errorf("completing query %q for catalog %q in location %q and project %q: %w", query, catalogID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Completed query %q with %d suggestions:\n", query, len(resp.GetCompletionResults()))
	for _, result := range resp.GetCompletionResults() {
		fmt.Fprintf(w, "Suggestion: %s\n", result.GetSuggestion())
	}

	return nil
}

// [END retail_v2alpha_completionservice_complete_query]