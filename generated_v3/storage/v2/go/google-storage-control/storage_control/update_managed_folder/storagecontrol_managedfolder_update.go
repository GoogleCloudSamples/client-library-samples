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

// [START storage_v2_storagecontrol_managedfolder_update]

import (
	"context"
	"fmt"
	"io"

	storage "cloud.google.com/go/storage/control/apiv2"
	"cloud.google.com/go/storage/control/apiv2/controlpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateManagedFolder updates the configuration of an existing managed folder.
func updateManagedFolder(ctx context.Context, w io.Writer, projectID string, bucketID string, managedFolderID string) error {
	_ = projectID // Cloud Storage Control API requires "_" as the project identifier for bucket resources.
	managedFolder := &controlpb.ManagedFolder{
		Name: fmt.Sprintf("projects/_/buckets/%s/managedFolders/%s", bucketID, managedFolderID),
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"rapid_cache_config"},
	}

	client, err := storage.NewStorageControlClient(ctx)
	if err != nil {
		return fmt.Errorf("NewStorageControlClient failed: %w", err)
	}
	defer client.Close()

	req := &controlpb.UpdateManagedFolderRequest{
		ManagedFolder: managedFolder,
		UpdateMask:    updateMask,
	}

	resp, err := client.UpdateManagedFolder(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateManagedFolder failed: %w", err)
	}

	fmt.Fprintf(w, "Updated managed folder: %s\n", resp.GetName())
	return nil
}

// [END storage_v2_storagecontrol_managedfolder_update]