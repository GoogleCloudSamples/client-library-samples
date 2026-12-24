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

// [START alloydb_v1beta_alloydbadmin_backup_get]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	alloydbpb "cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// getBackup retrieves details of an AlloyDB backup.
func getBackup(ctx context.Context, w io.Writer, projectID string, locationID string, backupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/backups/%s", projectID, locationID, backupID)

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.GetBackupRequest{
		Name: name,
	}

	backup, err := client.GetBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("GetBackup failed: %w", err)
	}

	fmt.Fprintf(w, "Backup name: %s\n", backup.GetName())
	fmt.Fprintf(w, "Backup state: %s\n", backup.GetState())

	return nil
}

// [END alloydb_v1beta_alloydbadmin_backup_get]
