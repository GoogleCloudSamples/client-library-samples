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

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// [START discoveryengine_v1beta_searchservice_search]

// search executes a search query against a serving configuration.
func search(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, servingConfigID string, query string) error {
	servingConfig := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/servingConfigs/%s", projectID, locationID, dataStoreID, servingConfigID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-discoveryengine.googleapis.com:443", locationID)))
	}

	client, err := discoveryengine.NewSearchClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewSearchClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.SearchRequest{
		ServingConfig: servingConfig,
		Query:         query,
		PageSize:      10,
	}

	it := client.Search(ctx, req)
	count := 0
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("Search failed: %w", err)
		}
		count++
		fmt.Fprintf(w, "Result ID: %s\n", resp.GetId())
	}
	fmt.Fprintf(w, "Total Results: %d\n", count)

	return nil
}

// [END discoveryengine_v1beta_searchservice_search]