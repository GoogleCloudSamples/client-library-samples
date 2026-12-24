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

// [START discoveryengine_v1alpha_documentservice_document_create]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// createDocument creates a document in the specified Discovery Engine data store branch.
func createDocument(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, branchID string, documentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/branches/%s", projectID, locationID, dataStoreID, branchID)
	document := &discoveryenginepb.Document{
		Data: &discoveryenginepb.Document_JsonData{
			JsonData: `{"title": "Sample Document", "body": "Sample Content"}`,
		},
	}

	client, err := discoveryengine.NewDocumentClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDocumentClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateDocumentRequest{
		Parent:     parent,
		Document:   document,
		DocumentId: documentID,
	}

	resp, err := client.CreateDocument(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateDocument failed: %w", err)
	}

	fmt.Fprintf(w, "Created document: %s\n", resp.GetName())
	fmt.Fprintf(w, "Document ID: %s\n", resp.GetId())
	return nil
}

// [END discoveryengine_v1alpha_documentservice_document_create]
