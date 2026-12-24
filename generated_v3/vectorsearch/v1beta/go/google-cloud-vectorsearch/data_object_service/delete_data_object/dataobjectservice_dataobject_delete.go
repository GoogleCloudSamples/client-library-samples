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

// [START vectorsearch_v1beta_dataobjectservice_dataobject_delete]

import (
	"context"
	"fmt"
	"io"

	vectorsearch "cloud.google.com/go/vectorsearch/apiv1beta"
	"cloud.google.com/go/vectorsearch/apiv1beta/vectorsearchpb"
)

// deleteDataObject deletes an existing DataObject by ID.
func deleteDataObject(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataObjectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataObjects/%s", projectID, locationID, collectionID, dataObjectID)

	client, err := vectorsearch.NewDataObjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataObjectClient: %w", err)
	}
	defer client.Close()

	req := &vectorsearchpb.DeleteDataObjectRequest{
		Name: name,
	}

	if err := client.DeleteDataObject(ctx, req); err != nil {
		return fmt.Errorf("deleting data object %q in collection %q in location %q in project %q: %w", dataObjectID, collectionID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted data object: %s\n", name)

	return nil
}

// [END vectorsearch_v1beta_dataobjectservice_dataobject_delete]