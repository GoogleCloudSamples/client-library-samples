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

// [START gkebackup_v1_backupforgke_volumebackup_get]

import (
	"context"
	"fmt"
	"io"

	gkebackup "cloud.google.com/go/gkebackup/apiv1"
	gkebackuppb "cloud.google.com/go/gkebackup/apiv1/gkebackuppb"
)

// getVolumeBackup retrieves the details of a specific VolumeBackup resource.
func getVolumeBackup(ctx context.Context, w io.Writer, projectID string, locationID string, backupPlanID string, backupID string, volumeBackupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/backupPlans/%s/backups/%s/volumeBackups/%s",
		projectID, locationID, backupPlanID, backupID, volumeBackupID)

	client, err := gkebackup.NewBackupForGKEClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBackupForGKEClient failed: %w", err)
	}
	defer client.Close()

	req := &gkebackuppb.GetVolumeBackupRequest{
		Name: name,
	}

	resp, err := client.GetVolumeBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("GetVolumeBackup failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved VolumeBackup: %s\n", resp.GetName())
	fmt.Fprintf(w, "State: %s\n", resp.GetState())

	return nil
}

// [END gkebackup_v1_backupforgke_volumebackup_get]