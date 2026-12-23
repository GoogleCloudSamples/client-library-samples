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

// [START storage_v2_storagecontrol_folder_get]

import (
	"context"
	"fmt"
	"io"

	control "cloud.google.com/go/storage/control/apiv2"
	controlpb "cloud.google.com/go/storage/control/apiv2/controlpb"
)

// getFolder retrieves metadata for a folder in a hierarchical namespace enabled bucket.
func getFolder(ctx context.Context, w io.Writer, projectID string, bucketID string, folderID string) error {
	// Cloud Storage Control API requires "_" as the project identifier in bucket resource paths.
	name := fmt.Sprintf("projects/_/buckets/%s/folders/%s", bucketID, folderID)

	client, err := control.NewStorageControlClient(ctx)
	if err != nil {
		return fmt.Errorf("creating StorageControlClient: %w", err)
	}
	defer client.Close()

	req := &controlpb.GetFolderRequest{
		Name: name,
	}

	folder, err := client.GetFolder(ctx, req)
	if err != nil {
		return fmt.Errorf("getting folder %q in bucket %q and project %q: %w", folderID, bucketID, projectID, err)
	}

	fmt.Fprintf(w, "Folder: %s\n", folder.GetName())
	return nil
}

// [END storage_v2_storagecontrol_folder_get]