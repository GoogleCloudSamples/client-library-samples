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

// [START vectorsearch_v1beta_dataobjectservice_dataobject_update]

import (
	"context"
	"fmt"
	"io"

	vectorsearch "cloud.google.com/go/vectorsearch/apiv1beta"
	"cloud.google.com/go/vectorsearch/apiv1beta/vectorsearchpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
	"google.golang.org/protobuf/types/known/structpb"
)

// updateDataObject updates an existing data object in a Vector Search collection.
func updateDataObject(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataObjectID string) error {
	dataObject := &vectorsearchpb.DataObject{
		Name: fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataObjects/%s", projectID, locationID, collectionID, dataObjectID),
		Data: &structpb.Struct{
			Fields: map[string]*structpb.Value{
				"title": structpb.NewStringValue("Updated title"),
			},
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"data"},
	}

	client, err := vectorsearch.NewDataObjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataObjectClient: %w", err)
	}
	defer client.Close()

	req := &vectorsearchpb.UpdateDataObjectRequest{
		DataObject: dataObject,
		UpdateMask: updateMask,
	}

	res, err := client.UpdateDataObject(ctx, req)
	if err != nil {
		return fmt.Errorf("updating data object %q in collection %q in project %q (location: %q): %w", dataObjectID, collectionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated data object: %s\n", res.GetName())
	return nil
}

// [END vectorsearch_v1beta_dataobjectservice_dataobject_update]