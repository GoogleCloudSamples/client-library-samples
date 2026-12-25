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

// [START vectorsearch_v1_dataobjectsearchservice_aggregate_data_objects]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/vectorsearch/apiv1"
	"cloud.google.com/go/vectorsearch/apiv1/vectorsearchpb"
)

// Use the AggregateDataObjects method.
func aggregateDataObjects(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s", projectID, locationID, collectionID)
	aggregate := vectorsearchpb.AggregationMethod_COUNT

	client, err := vectorsearch.NewDataObjectSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataObjectSearchClient: %w", err)
	}
	defer client.Close()

	req := &vectorsearchpb.AggregateDataObjectsRequest{
		Parent:    parent,
		Aggregate: aggregate,
	}

	resp, err := client.AggregateDataObjects(ctx, req)
	if err != nil {
		return fmt.Errorf("aggregating data objects in collection %q in project %q and location %q: %w", collectionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Successfully aggregated data objects: %v\n", resp)
	return nil
}

// [END vectorsearch_v1_dataobjectsearchservice_aggregate_data_objects]