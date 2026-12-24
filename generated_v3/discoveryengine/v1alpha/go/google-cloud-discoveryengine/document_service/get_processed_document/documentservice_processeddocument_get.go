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

// [START discoveryengine_v1alpha_documentservice_processeddocument_get]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// getProcessedDocument retrieves the processed document layout and content for an existing document.
func getProcessedDocument(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, branchID string, documentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/branches/%s/documents/%s", projectID, locationID, dataStoreID, branchID, documentID)
	processedDocumentType := discoveryenginepb.GetProcessedDocumentRequest_PARSED_DOCUMENT

	client, err := discoveryengine.NewDocumentClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDocumentClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.GetProcessedDocumentRequest{
		Name:                  name,
		ProcessedDocumentType: processedDocumentType,
	}

	resp, err := client.GetProcessedDocument(ctx, req)
	if err != nil {
		return fmt.Errorf("GetProcessedDocument: %w", err)
	}

	fmt.Fprintf(w, "Document: %s\nJSON Data: %s\n", resp.GetDocument(), resp.GetJsonData())
	return nil
}

// [END discoveryengine_v1alpha_documentservice_processeddocument_get]