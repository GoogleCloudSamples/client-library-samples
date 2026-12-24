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

// [START firestore_v1_firestore_document_update]

import (
	"context"
	"fmt"
	"io"

	firestore "cloud.google.com/go/firestore/apiv1"
	"cloud.google.com/go/firestore/apiv1/firestorepb"
)

// updateDocument updates a document using a document mask.
func updateDocument(ctx context.Context, w io.Writer, projectID string, databaseID string, documentPath string) error {
	document := &firestorepb.Document{
		Name: fmt.Sprintf("projects/%s/databases/%s/documents/%s", projectID, databaseID, documentPath),
		Fields: map[string]*firestorepb.Value{
			"description": {
				ValueType: &firestorepb.Value_StringValue{
					StringValue: "Updated document description",
				},
			},
		},
	}
	updateMask := &firestorepb.DocumentMask{
		FieldPaths: []string{"description"},
	}

	client, err := firestore.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("firestore.NewClient: %w", err)
	}
	defer client.Close()

	req := &firestorepb.UpdateDocumentRequest{
		Document:   document,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateDocument(ctx, req)
	if err != nil {
		return fmt.Errorf("client.UpdateDocument: %w", err)
	}

	fmt.Fprintf(w, "Updated document: %s\n", resp.GetName())
	return nil
}

// [END firestore_v1_firestore_document_update]