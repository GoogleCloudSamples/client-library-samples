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

// [START gkebackup_v1_backupforgke_restorechannel_delete]

import (
	"context"
	"fmt"
	"io"

	gkebackup "cloud.google.com/go/gkebackup/apiv1"
	"cloud.google.com/go/gkebackup/apiv1/gkebackuppb"
)

// deleteRestoreChannel deletes an existing RestoreChannel in Backup for GKE.
func deleteRestoreChannel(ctx context.Context, w io.Writer, projectID string, locationID string, restoreChannelID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/restoreChannels/%s", projectID, locationID, restoreChannelID)

	client, err := gkebackup.NewBackupForGKEClient(ctx)
	if err != nil {
		return fmt.Errorf("creating BackupForGKEClient: %w", err)
	}
	defer client.Close()

	req := &gkebackuppb.DeleteRestoreChannelRequest{
		Name: name,
	}

	op, err := client.DeleteRestoreChannel(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting restore channel %q in location %q of project %q: %w", restoreChannelID, locationID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for deletion of restore channel %q in location %q of project %q: %w", restoreChannelID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted restore channel: %s\n", name)
	return nil
}

// [END gkebackup_v1_backupforgke_restorechannel_delete]