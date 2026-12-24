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

// [START vectorsearch_v1beta_vectorsearchservice_collection_delete]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/vectorsearch/apiv1beta"
	"cloud.google.com/go/vectorsearch/apiv1beta/vectorsearchpb"
)

// deleteCollection deletes an existing collection using VectorSearchService.
func deleteCollection(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/collections/%s", projectID, locationID, collectionID)

	client, err := vectorsearch.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &vectorsearchpb.DeleteCollectionRequest{
		Name: name,
	}

	op, err := client.DeleteCollection(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting collection %q in project %q, location %q: %w", collectionID, projectID, locationID, err)
	}

	// DeleteCollection is a long-running operation; wait for it to complete.
	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for collection %q deletion in project %q, location %q: %w", collectionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted collection: %s\n", name)

	return nil
}

// [END vectorsearch_v1beta_vectorsearchservice_collection_delete]