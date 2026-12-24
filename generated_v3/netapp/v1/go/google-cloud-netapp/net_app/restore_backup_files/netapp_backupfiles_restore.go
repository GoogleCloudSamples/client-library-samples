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

// [START netapp_v1_netapp_restore_backup_files]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	"cloud.google.com/go/netapp/apiv1/netapppb"
)

// restoreBackupFiles restores specified files from an existing backup into a destination volume.
func restoreBackupFiles(ctx context.Context, w io.Writer, projectID string, locationID string, backupVaultID string, backupID string, volumeID string) error {
	backup := fmt.Sprintf("projects/%s/locations/%s/backupVaults/%s/backups/%s", projectID, locationID, backupVaultID, backupID)
	name := fmt.Sprintf("projects/%s/locations/%s/volumes/%s", projectID, locationID, volumeID)
	fileList := []string{"/file1.txt"}
	restoreDestinationPath := "/restored_files"

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.RestoreBackupFilesRequest{
		Name:                   name,
		Backup:                 backup,
		FileList:               fileList,
		RestoreDestinationPath: restoreDestinationPath,
	}

	op, err := client.RestoreBackupFiles(ctx, req)
	if err != nil {
		return fmt.Errorf("RestoreBackupFiles failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Restored backup files: %v\n", resp)
	return nil
}

// [END netapp_v1_netapp_restore_backup_files]