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

// [START gkebackup_v1_backupforgke_backup_delete]

import (
	"context"
	"fmt"
	"io"

	gkebackup "cloud.google.com/go/gkebackup/apiv1"
	gkebackuppb "cloud.google.com/go/gkebackup/apiv1/gkebackuppb"
)

// deleteBackup deletes an existing backup in Backup for GKE.
func deleteBackup(ctx context.Context, w io.Writer, projectID string, locationID string, backupPlanID string, backupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/backupPlans/%s/backups/%s", projectID, locationID, backupPlanID, backupID)

	client, err := gkebackup.NewBackupForGKEClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBackupForGKEClient failed: %w", err)
	}
	defer client.Close()

	req := &gkebackuppb.DeleteBackupRequest{
		Name: name,
	}

	op, err := client.DeleteBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteBackup failed: %w", err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Backup deleted: %s\n", name)

	return nil
}

// [END gkebackup_v1_backupforgke_backup_delete]