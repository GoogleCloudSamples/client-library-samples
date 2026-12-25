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

// [START vectorsearch_v1beta_dataobjectservice_dataobject_get]

import (
	"context"
	"fmt"
	"io"

	vectorsearch "cloud.google.com/go/vectorsearch/apiv1beta"
	vectorsearchpb "cloud.google.com/go/vectorsearch/apiv1beta/vectorsearchpb"
)

// getDataObject retrieves a data object from a collection.
func getDataObject(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataObjectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataObjects/%s", projectID, locationID, collectionID, dataObjectID)

	client, err := vectorsearch.NewDataObjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataObjectClient: %w", err)
	}
	defer client.Close()

	req := &vectorsearchpb.GetDataObjectRequest{
		Name: name,
	}

	resp, err := client.GetDataObject(ctx, req)
	if err != nil {
		return fmt.Errorf("getting data object %q in collection %q (location %q, project %q): %w", dataObjectID, collectionID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved data object: %s\n", resp.GetName())

	return nil
}

// [END vectorsearch_v1beta_dataobjectservice_dataobject_get]