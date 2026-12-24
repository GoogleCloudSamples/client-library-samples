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

// [START discoveryengine_v1_documentservice_import_documents]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	"cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/structpb"
)

// importDocuments imports documents into a data store branch using an inline source.
func importDocuments(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string, branchID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataStores/%s/branches/%s",
		projectID, locationID, collectionID, dataStoreID, branchID)

	structData, err := structpb.NewStruct(map[string]any{
		"title": "Example Document",
	})
	if err != nil {
		return fmt.Errorf("structpb.NewStruct failed: %w", err)
	}

	inlineSource := &discoveryenginepb.ImportDocumentsRequest_InlineSource{
		Documents: []*discoveryenginepb.Document{
			{
				Id: "example-document-id",
				Data: &discoveryenginepb.Document_StructData{
					StructData: structData,
				},
			},
		},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-discoveryengine.googleapis.com:443", locationID)))
	}

	client, err := discoveryengine.NewDocumentClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewDocumentClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ImportDocumentsRequest{
		Parent: parent,
		Source: &discoveryenginepb.ImportDocumentsRequest_InlineSource_{
			InlineSource: inlineSource,
		},
	}

	op, err := client.ImportDocuments(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportDocuments failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	if len(resp.GetErrorSamples()) > 0 {
		return fmt.Errorf("ImportDocuments completed with errors: %v", resp.GetErrorSamples())
	}

	fmt.Fprintf(w, "Imported documents successfully: %v\n", resp)
	return nil
}

// [END discoveryengine_v1_documentservice_import_documents]