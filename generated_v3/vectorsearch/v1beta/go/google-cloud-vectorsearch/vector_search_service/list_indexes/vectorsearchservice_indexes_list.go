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

// [START vectorsearch_v1beta_vectorsearchservice_indexes_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	vectorsearch "cloud.google.com/go/vectorsearch/apiv1beta"
	"cloud.google.com/go/vectorsearch/apiv1beta/vectorsearchpb"
	"google.golang.org/api/iterator"
)

// listIndexes lists all vector search indexes in a specified collection.
func listIndexes(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s", projectID, locationID, collectionID)

	client, err := vectorsearch.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating vector search client: %w", err)
	}
	defer client.Close()

	req := &vectorsearchpb.ListIndexesRequest{
		Parent: parent,
	}

	it := client.ListIndexes(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing indexes for collection %q in location %q and project %q: %w", collectionID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Index: %s\n", resp.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintf(w, "No indexes found in collection %s\n", collectionID)
	}

	return nil
}

// [END vectorsearch_v1beta_vectorsearchservice_indexes_list]