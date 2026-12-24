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

// [START sqladmin_v1beta4_sqlbackupsservice_backup_update]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
	fieldmaskpb "google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateBackup updates the metadata of an existing final backup.
func updateBackup(ctx context.Context, w io.Writer, projectID string, backupID string) error {
	backup := &sqladminpb.Backup{
		Name:        fmt.Sprintf("projects/%s/backups/%s", projectID, backupID),
		Description: "Updated backup description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := sqladmin.NewSqlBackupsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlBackupsRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.UpdateBackupRequest{
		Backup:     backup,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateBackup failed: %w", err)
	}

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient failed: %w", err)
	}
	defer opsClient.Close()

	for op.GetStatus() != sqladminpb.Operation_DONE {
		if err := ctx.Err(); err != nil {
			return err
		}
		time.Sleep(500 * time.Millisecond)
		op, err = opsClient.Get(ctx, &sqladminpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("waiting for operation failed: %w", err)
		}
	}

	if opErr := op.GetError(); opErr != nil && len(opErr.GetErrors()) > 0 {
		return fmt.Errorf("operation failed: %v", opErr.GetErrors())
	}

	fmt.Fprintf(w, "Updated backup: %s\n", backup.GetName())

	return nil
}

// [END sqladmin_v1beta4_sqlbackupsservice_backup_update]