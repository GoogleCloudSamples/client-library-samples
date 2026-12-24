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

// [START discoveryengine_v1beta_documentservice_import_documents]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	"cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
	"google.golang.org/protobuf/types/known/structpb"
)

// importDocuments imports documents into a data store branch from an inline source.
func importDocuments(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, branchID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/branches/%s", projectID, locationID, dataStoreID, branchID)

	docStruct := &structpb.Struct{
		Fields: map[string]*structpb.Value{
			"title": structpb.NewStringValue("Example Document"),
		},
	}
	doc := &discoveryenginepb.Document{
		Id: "example-doc-1",
		Data: &discoveryenginepb.Document_StructData{
			StructData: docStruct,
		},
	}
	inlineSource := &discoveryenginepb.ImportDocumentsRequest_InlineSource{
		Documents: []*discoveryenginepb.Document{doc},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"struct_data"},
	}

	client, err := discoveryengine.NewDocumentClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDocumentClient failed: %w", err)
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
		return fmt.Errorf("ImportDocuments failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Import documents operation completed: %s\n", op.Name())
	if len(resp.GetErrorSamples()) > 0 {
		fmt.Fprintf(w, "Encountered %d error samples during import\n", len(resp.GetErrorSamples()))
	}

	return nil
}

// [END discoveryengine_v1beta_documentservice_import_documents]