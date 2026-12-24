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

// [START discoveryengine_v1beta_documentservice_documents_list]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/api/iterator"
)

// listDocuments lists documents in the specified data store branch.
func listDocuments(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, branchID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/branches/%s", projectID, locationID, dataStoreID, branchID)

	client, err := discoveryengine.NewDocumentClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDocumentClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListDocumentsRequest{
		Parent: parent,
	}

	it := client.ListDocuments(ctx, req)
	for {
		doc, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate documents: %w", err)
		}
		fmt.Fprintf(w, "Document ID: %s, Name: %s\n", doc.GetId(), doc.GetName())
	}

	return nil
}

// [END discoveryengine_v1beta_documentservice_documents_list]