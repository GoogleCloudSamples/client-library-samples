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

// [START vectorsearch_v1_dataobjectservice_dataobjects_batchdelete]

import (
	"context"
	"fmt"
	"io"

	vectorsearch "cloud.google.com/go/vectorsearch/apiv1"
	"cloud.google.com/go/vectorsearch/apiv1/vectorsearchpb"
)

// batchDeleteDataObjects deletes data objects in a batch request.
func batchDeleteDataObjects(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataObjectID string) error {
	client, err := vectorsearch.NewDataObjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataObjectClient: %w", err)
	}
	defer client.Close()

	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s", projectID, locationID, collectionID)
	requests := []*vectorsearchpb.DeleteDataObjectRequest{
		{
			Name: fmt.Sprintf("%s/dataObjects/%s", parent, dataObjectID),
		},
	}

	req := &vectorsearchpb.BatchDeleteDataObjectsRequest{
		Parent:   parent,
		Requests: requests,
	}

	if err := client.BatchDeleteDataObjects(ctx, req); err != nil {
		return fmt.Errorf("batch deleting data object %q in collection %q (project %q, location %q): %w", dataObjectID, collectionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted data object %s from collection %s\n", dataObjectID, collectionID)
	return nil
}

// [END vectorsearch_v1_dataobjectservice_dataobjects_batchdelete]