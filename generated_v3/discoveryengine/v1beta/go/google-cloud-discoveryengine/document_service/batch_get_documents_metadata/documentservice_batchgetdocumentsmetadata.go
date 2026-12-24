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

// [START discoveryengine_v1beta_documentservice_batch_get_documents_metadata]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/api/option"
)

// batchGetDocumentsMetadata retrieves metadata for documents matching specific criteria.
func batchGetDocumentsMetadata(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, branchID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/branches/%s", projectID, locationID, dataStoreID, branchID)
	matcher := &discoveryenginepb.BatchGetDocumentsMetadataRequest_Matcher{
		Matcher: &discoveryenginepb.BatchGetDocumentsMetadataRequest_Matcher_UrisMatcher{
			UrisMatcher: &discoveryenginepb.BatchGetDocumentsMetadataRequest_UrisMatcher{
				Uris: []string{"https://example.com/page1"},
			},
		},
	}

	// Regional endpoints must be specified for locations other than global.
	var clientOptions []option.ClientOption
	if locationID != "global" && locationID != "" {
		clientOptions = append(clientOptions, option.WithEndpoint(fmt.Sprintf("%s-discoveryengine.googleapis.com:443", locationID)))
	}

	client, err := discoveryengine.NewDocumentClient(ctx, clientOptions...)
	if err != nil {
		return fmt.Errorf("NewDocumentClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.BatchGetDocumentsMetadataRequest{
		Parent:  parent,
		Matcher: matcher,
	}

	resp, err := client.BatchGetDocumentsMetadata(ctx, req)
	if err != nil {
		return fmt.Errorf("BatchGetDocumentsMetadata: %w", err)
	}

	fmt.Fprintf(w, "Retrieved metadata for %d documents\n", len(resp.GetDocumentsMetadata()))
	for _, doc := range resp.GetDocumentsMetadata() {
		fmt.Fprintf(w, "URI: %s, State: %s\n", doc.GetMatcherValue().GetUri(), doc.GetState())
	}

	return nil
}

// [END discoveryengine_v1beta_documentservice_batch_get_documents_metadata]