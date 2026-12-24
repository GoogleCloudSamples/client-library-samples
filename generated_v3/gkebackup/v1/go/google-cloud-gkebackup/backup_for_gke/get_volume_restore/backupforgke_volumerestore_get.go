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

// [START gkebackup_v1_backupforgke_volumerestore_get]

import (
	"context"
	"fmt"
	"io"

	gkebackup "cloud.google.com/go/gkebackup/apiv1"
	gkebackuppb "cloud.google.com/go/gkebackup/apiv1/gkebackuppb"
)

// getVolumeRestore retrieves a specific VolumeRestore resource from Backup for GKE.
func getVolumeRestore(ctx context.Context, w io.Writer, projectID string, locationID string, restorePlanID string, restoreID string, volumeRestoreID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/restorePlans/%s/restores/%s/volumeRestores/%s",
		projectID, locationID, restorePlanID, restoreID, volumeRestoreID)

	client, err := gkebackup.NewBackupForGKEClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBackupForGKEClient failed: %w", err)
	}
	defer client.Close()

	req := &gkebackuppb.GetVolumeRestoreRequest{
		Name: name,
	}

	resp, err := client.GetVolumeRestore(ctx, req)
	if err != nil {
		return fmt.Errorf("GetVolumeRestore failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved VolumeRestore: %s\nState: %s\n", resp.GetName(), resp.GetState())
	return nil
}

// [END gkebackup_v1_backupforgke_volumerestore_get]