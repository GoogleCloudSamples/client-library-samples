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

// [START storage_v2_storagecontrol_view_object_full_context]

import (
	"context"
	"fmt"
	"io"

	storage "cloud.google.com/go/storage/control/apiv2"
	"cloud.google.com/go/storage/control/apiv2/controlpb"
)

// viewObjectFullContext retrieves the full context associated with a Cloud Storage object.
func viewObjectFullContext(ctx context.Context, w io.Writer, projectID string, bucketID string, objectID string, contextKey string) error {
	// Cloud Storage Control API requires "_" as the project identifier in resource names.
	projectID = "_"
	name := fmt.Sprintf("projects/%s/buckets/%s/objects/%s", projectID, bucketID, objectID)

	client, err := storage.NewStorageControlClient(ctx)
	if err != nil {
		return fmt.Errorf("NewStorageControlClient: %w", err)
	}
	defer client.Close()

	req := &controlpb.ViewObjectFullContextRequest{
		Name:       name,
		ContextKey: contextKey,
	}

	resp, err := client.ViewObjectFullContext(ctx, req)
	if err != nil {
		return fmt.Errorf("ViewObjectFullContext: %w", err)
	}

	fmt.Fprintf(w, "Retrieved full context for object %s: %v\n", name, resp)

	return nil
}

// [END storage_v2_storagecontrol_view_object_full_context]