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

// [START gkebackup_v1_backupforgke_backup_create]

import (
	"context"
	"fmt"
	"io"

	gkebackup "cloud.google.com/go/gkebackup/apiv1"
	gkebackuppb "cloud.google.com/go/gkebackup/apiv1/gkebackuppb"
)

// createBackup creates a backup for an existing BackupPlan.
func createBackup(ctx context.Context, w io.Writer, projectID string, locationID string, backupPlanID string, backupID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/backupPlans/%s", projectID, locationID, backupPlanID)
	backup := &gkebackuppb.Backup{
		Description: "Backup created via Backup for GKE sample",
	}

	client, err := gkebackup.NewBackupForGKEClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBackupForGKEClient failed: %w", err)
	}
	defer client.Close()

	req := &gkebackuppb.CreateBackupRequest{
		Parent:   parent,
		Backup:   backup,
		BackupId: backupID,
	}

	op, err := client.CreateBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateBackup failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("CreateBackup operation failed: %w", err)
	}

	fmt.Fprintf(w, "Backup created: %s\n", resp.GetName())
	return nil
}

// [END gkebackup_v1_backupforgke_backup_create]