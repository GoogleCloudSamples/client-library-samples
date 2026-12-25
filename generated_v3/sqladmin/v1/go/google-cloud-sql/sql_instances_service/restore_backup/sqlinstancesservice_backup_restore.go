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

// [START sqladmin_v1_sqlinstancesservice_restore_backup]

import (
	"context"
	"fmt"
	"io"
	"strings"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1"
	"cloud.google.com/go/sql/apiv1/sqlpb"
)

// restoreBackup restores a Cloud SQL instance from an existing backup.
func restoreBackup(ctx context.Context, w io.Writer, projectID string, instanceID string, backupID string) error {
	backupName := backupID
	if !strings.HasPrefix(backupName, "projects/") {
		backupName = fmt.Sprintf("projects/%s/backups/%s", projectID, backupID)
	}

	body := &sqlpb.InstancesRestoreBackupRequest{
		Backup: backupName,
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesRestoreBackupRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.RestoreBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("client.RestoreBackup failed: %w", err)
	}

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient failed: %w", err)
	}
	defer opsClient.Close()

	// Wait for the restore operation to complete.
	for op.GetStatus() != sqlpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(5 * time.Second):
		}

		op, err = opsClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("opsClient.Get failed: %w", err)
		}
	}

	if op.GetError() != nil {
		return fmt.Errorf("restore backup operation failed: %v", op.GetError())
	}

	fmt.Fprintf(w, "Backup: %s\nInstance ID: %s\nOperation ID: %s\nStatus: %s\n", backupName, instanceID, op.GetName(), op.GetStatus())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_restore_backup]