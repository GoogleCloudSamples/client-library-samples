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

// [START discoveryengine_v1alpha_documentservice_document_update]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
	"google.golang.org/protobuf/types/known/structpb"
)

// updateDocument updates an existing document in a Discovery Engine data store.
func updateDocument(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, branchID string, documentID string) error {
	client, err := discoveryengine.NewDocumentClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDocumentClient failed: %w", err)
	}
	defer client.Close()

	docName := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/branches/%s/documents/%s",
		projectID, locationID, dataStoreID, branchID, documentID)

	structData, err := structpb.NewStruct(map[string]any{
		"title": "Updated Document Title",
	})
	if err != nil {
		return fmt.Errorf("structpb.NewStruct failed: %w", err)
	}

	document := &discoveryenginepb.Document{
		Name: docName,
		Data: &discoveryenginepb.Document_StructData{
			StructData: structData,
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"struct_data"},
	}

	req := &discoveryenginepb.UpdateDocumentRequest{
		Document:   document,
		UpdateMask: updateMask,
	}

	res, err := client.UpdateDocument(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateDocument failed: %w", err)
	}

	fmt.Fprintf(w, "Updated document: %s\n", res.GetName())
	return nil
}

// [END discoveryengine_v1alpha_documentservice_document_update]