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

// [START discoveryengine_v1alpha_documentservice_import_documents]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
	"google.golang.org/protobuf/types/known/structpb"
)

// importDocuments imports documents into a data store branch using an inline source.
func importDocuments(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, branchID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/branches/%s", projectID, locationID, dataStoreID, branchID)

	structData, err := structpb.NewStruct(map[string]any{
		"title": "Example Document",
	})
	if err != nil {
		return fmt.Errorf("structpb.NewStruct: %w", err)
	}

	inlineSource := &discoveryenginepb.ImportDocumentsRequest_InlineSource{
		Documents: []*discoveryenginepb.Document{
			{
				Id: "example-doc-1",
				Data: &discoveryenginepb.Document_StructData{
					StructData: structData,
				},
			},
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

	req := &discoveryenginepb.ImportDocumentsRequest{
		Parent: parent,
		Source: &discoveryenginepb.ImportDocumentsRequest_InlineSource_{
			InlineSource: inlineSource,
		},
		UpdateMask: updateMask,
	}

	op, err := client.ImportDocuments(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportDocuments: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	if len(resp.GetErrorSamples()) > 0 {
		return fmt.Errorf("ImportDocuments completed with errors: %v", resp.GetErrorSamples())
	}

	fmt.Fprintf(w, "Import documents operation completed for %s\n", parent)
	return nil
}

// [END discoveryengine_v1alpha_documentservice_import_documents]