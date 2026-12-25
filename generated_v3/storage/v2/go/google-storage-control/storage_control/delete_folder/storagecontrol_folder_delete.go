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

// [START storage_v2_storagecontrol_folder_delete]

import (
	"context"
	"fmt"
	"io"
	"strings"

	storage "cloud.google.com/go/storage/control/apiv2"
	controlpb "cloud.google.com/go/storage/control/apiv2/controlpb"
)

// deleteFolder deletes an empty folder in a hierarchical namespace bucket.
func deleteFolder(ctx context.Context, w io.Writer, projectID string, bucketID string, folderID string) error {
	folderID = strings.TrimLeft(folderID, "/")
	if folderID != "" && !strings.HasSuffix(folderID, "/") {
		folderID += "/"
	}
	name := fmt.Sprintf("projects/_/buckets/%s/folders/%s", bucketID, folderID)

	client, err := storage.NewStorageControlClient(ctx)
	if err != nil {
		return fmt.Errorf("NewStorageControlClient: %w", err)
	}
	defer client.Close()

	req := &controlpb.DeleteFolderRequest{
		Name: name,
	}

	if err := client.DeleteFolder(ctx, req); err != nil {
		return fmt.Errorf("DeleteFolder: %w", err)
	}

	fmt.Fprintf(w, "Deleted folder: %s\n", name)
	return nil
}

// [END storage_v2_storagecontrol_folder_delete]