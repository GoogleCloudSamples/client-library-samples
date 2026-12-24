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

// [START storage_v2_storagecontrol_folderrecursive_delete]

import (
	"context"
	"fmt"
	"io"

	control "cloud.google.com/go/storage/control/apiv2"
	"cloud.google.com/go/storage/control/apiv2/controlpb"
)

// deleteFolderRecursive deletes an existing folder and all its contents recursively in a hierarchical namespace bucket.
func deleteFolderRecursive(ctx context.Context, w io.Writer, projectID string, bucketID string, folderID string) error {
	// The Cloud Storage Control API requires "_" as the project identifier in folder resource paths.
	name := fmt.Sprintf("projects/_/buckets/%s/folders/%s", bucketID, folderID)

	client, err := control.NewStorageControlClient(ctx)
	if err != nil {
		return fmt.Errorf("creating storage control client: %w", err)
	}
	defer client.Close()

	req := &controlpb.DeleteFolderRecursiveRequest{
		Name: name,
	}

	op, err := client.DeleteFolderRecursive(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting folder %q recursively in bucket %q and project %q: %w", folderID, bucketID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for recursive folder deletion of %q in bucket %q and project %q: %w", folderID, bucketID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted folder %s recursively\n", folderID)

	return nil
}

// [END storage_v2_storagecontrol_folderrecursive_delete]