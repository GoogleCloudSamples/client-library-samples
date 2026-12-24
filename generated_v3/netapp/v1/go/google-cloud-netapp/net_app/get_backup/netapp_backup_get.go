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

// [START netapp_v1_netapp_backup_get]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
)

// getBackup retrieves a NetApp backup resource by name.
func getBackup(ctx context.Context, w io.Writer, projectID string, locationID string, backupVaultID string, backupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/backupVaults/%s/backups/%s", projectID, locationID, backupVaultID, backupID)

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.GetBackupRequest{
		Name: name,
	}

	backup, err := client.GetBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("GetBackup failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved backup: %s\n", backup.GetName())
	return nil
}

// [END netapp_v1_netapp_backup_get]