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

// [START alloydb_v1alpha_alloydbadmin_backup_update]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1alpha"
	"cloud.google.com/go/alloydb/apiv1alpha/alloydbpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateBackup updates the description of an AlloyDB backup.
func updateBackup(ctx context.Context, w io.Writer, projectID string, locationID string, backupID string) error {
	backup := &alloydbpb.Backup{
		Name:        fmt.Sprintf("projects/%s/locations/%s/backups/%s", projectID, locationID, backupID),
		Description: "Updated backup description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("error: NewAlloyDBAdminClient failed for project %q, location %q, backup %q: %w", projectID, locationID, backupID, err)
	}
	defer client.Close()

	req := &alloydbpb.UpdateBackupRequest{
		UpdateMask: updateMask,
		Backup:     backup,
	}

	op, err := client.UpdateBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("error: failed to update backup %q in project %q, location %q: %w", backupID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("error: failed to wait for backup update operation for backup %q in project %q, location %q: %w", backupID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated backup: %s\n", resp.GetName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", resp.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "Description: %s\n", resp.GetDescription())
	fmt.Fprintf(w, "State: %s\n", resp.GetState())
	return nil
}

// [END alloydb_v1alpha_alloydbadmin_backup_update]
