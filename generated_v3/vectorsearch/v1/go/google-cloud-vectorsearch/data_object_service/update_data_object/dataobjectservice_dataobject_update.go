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

// [START vectorsearch_v1_dataobjectservice_dataobject_update]

import (
	"context"
	"fmt"
	"io"

	vectorsearch "cloud.google.com/go/vectorsearch/apiv1"
	vectorsearchpb "cloud.google.com/go/vectorsearch/apiv1/vectorsearchpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
	"google.golang.org/protobuf/types/known/structpb"
)

// updateDataObject updates an existing data object in a Vector Search collection.
func updateDataObject(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataObjectID string) error {
	client, err := vectorsearch.NewDataObjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataObjectClient: %w", err)
	}
	defer client.Close()

	data, err := structpb.NewStruct(map[string]any{
		"title": "Updated Title",
	})
	if err != nil {
		return fmt.Errorf("creating data struct for data object %q in collection %q, location %q, project %q: %w", dataObjectID, collectionID, locationID, projectID, err)
	}

	name := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataObjects/%s", projectID, locationID, collectionID, dataObjectID)
	dataObject := &vectorsearchpb.DataObject{
		Name: name,
		Data: data,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"data"},
	}

	req := &vectorsearchpb.UpdateDataObjectRequest{
		DataObject: dataObject,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateDataObject(ctx, req)
	if err != nil {
		return fmt.Errorf("updating data object %q in collection %q, location %q, project %q: %w", dataObjectID, collectionID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated data object: %s\n", resp.GetName())
	return nil
}

// [END vectorsearch_v1_dataobjectservice_dataobject_update]