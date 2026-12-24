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

// [START retail_v2alpha_searchservice_search]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
	"google.golang.org/api/iterator"
)

// search performs a product search query against the default catalog.
func search(ctx context.Context, w io.Writer, projectID string, visitorID string, query string) error {
	placement := fmt.Sprintf("projects/%s/locations/global/catalogs/default_catalog/servingConfigs/default_serving_config", projectID)

	client, err := retail.NewSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("creating retail search client: %w", err)
	}
	defer client.Close()

	req := &retailpb.SearchRequest{
		Placement: placement,
		VisitorId: visitorID,
		Query:     query,
		PageSize:  10,
	}

	it := client.Search(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("searching products for placement %q in project %q: %w", placement, projectID, err)
		}
		count++
		fmt.Fprintf(w, "Search result: %s\n", resp.GetId())
	}

	fmt.Fprintf(w, "Search completed with %d results.\n", count)
	return nil
}

// [END retail_v2alpha_searchservice_search]