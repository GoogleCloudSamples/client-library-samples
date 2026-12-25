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

// [START backupdr_v1_backupdr_backup_update]

import (
	"context"
	"fmt"
	"io"

	backupdr "cloud.google.com/go/backupdr/apiv1"
	"cloud.google.com/go/backupdr/apiv1/backupdrpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateBackup updates the labels of a backup resource.
func updateBackup(ctx context.Context, w io.Writer, projectID string, locationID string, backupVaultID string, dataSourceID string, backupID string) error {
	client, err := backupdr.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating BackupDR client: %w", err)
	}
	defer client.Close()

	backupName := fmt.Sprintf("projects/%s/locations/%s/backupVaults/%s/dataSources/%s/backups/%s",
		projectID, locationID, backupVaultID, dataSourceID, backupID)

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"labels"},
	}

	backup := &backupdrpb.Backup{
		Name: backupName,
		Labels: map[string]string{
			"env": "test",
		},
	}

	req := &backupdrpb.UpdateBackupRequest{
		UpdateMask: updateMask,
		Backup:     backup,
	}

	op, err := client.UpdateBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("updating backup %q in project %q, location %q: %w", backupID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for update on backup %q in project %q, location %q: %w", backupID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated backup: %s\n", resp.GetName())

	return nil
}

// [END backupdr_v1_backupdr_backup_update]