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

// [START discoveryengine_v1alpha_searchservice_search]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
	"google.golang.org/api/iterator"
)

// search executes a search query against a Discovery Engine serving config.
func search(ctx context.Context, w io.Writer, projectID string, engineID string, locationID string, query string) error {
	servingConfig := fmt.Sprintf("projects/%s/locations/%s/collections/default_collection/engines/%s/servingConfigs/default_serving_config", projectID, locationID, engineID)

	client, err := discoveryengine.NewSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSearchClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.SearchRequest{
		ServingConfig: servingConfig,
		Query:         query,
		PageSize:      10,
	}

	it := client.Search(ctx, req)
	resultCount := 0
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate search results: %w", err)
		}
		resultCount++
		fmt.Fprintf(w, "Result document ID: %s\n", resp.GetDocument().GetId())
	}
	fmt.Fprintf(w, "Search completed for query %q: %d result(s)\n", query, resultCount)

	return nil
}

// [END discoveryengine_v1alpha_searchservice_search]