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

// [START discoveryengine_v1beta_documentservice_purge_documents]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/api/option"
)

// purgeDocuments purges documents in a target branch.
func purgeDocuments(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, branchID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/default_collection/dataStores/%s/branches/%s", projectID, locationID, dataStoreID, branchID)
	filter := "*"
	force := true

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-discoveryengine.googleapis.com:443", locationID)))
	}

	client, err := discoveryengine.NewDocumentClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewDocumentClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.PurgeDocumentsRequest{
		Parent: parent,
		Filter: filter,
		Force:  force,
	}

	op, err := client.PurgeDocuments(ctx, req)
	if err != nil {
		return fmt.Errorf("PurgeDocuments: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Purged documents count: %d\n", resp.GetPurgeCount())

	return nil
}

// [END discoveryengine_v1beta_documentservice_purge_documents]