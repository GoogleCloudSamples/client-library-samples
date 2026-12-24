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

// [START discoveryengine_v1_documentservice_document_update]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
	"google.golang.org/protobuf/types/known/structpb"
)

// updateDocument updates structured metadata of an existing document.
func updateDocument(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, branchID string, documentID string) error {
	// Prepare updated structured schema fields for the document.
	structData, err := structpb.NewStruct(map[string]any{
		"title": "Updated Example Document Title",
	})
	if err != nil {
		return fmt.Errorf("structpb.NewStruct: %w", err)
	}

	docName := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/branches/%s/documents/%s",
		projectID, locationID, dataStoreID, branchID, documentID)

	document := &discoveryenginepb.Document{
		Name: docName,
		Data: &discoveryenginepb.Document_StructData{
			StructData: structData,
		},
	}

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"struct_data"},
	}

	client, err := discoveryengine.NewDocumentClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDocumentClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.UpdateDocumentRequest{
		Document:   document,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateDocument(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateDocument: %w", err)
	}

	fmt.Fprintf(w, "Updated document: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1_documentservice_document_update]