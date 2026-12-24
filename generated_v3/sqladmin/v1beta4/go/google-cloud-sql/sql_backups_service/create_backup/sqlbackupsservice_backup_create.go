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

// [START sqladmin_v1beta4_sqlbackupsservice_backup_create]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// createBackup creates a backup of a Cloud SQL instance.
func createBackup(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)
	backup := &sqlpb.Backup{
		Instance:    instanceID,
		Description: "Manual on-demand backup",
	}

	client, err := sqladmin.NewSqlBackupsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlBackupsRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.CreateBackupRequest{
		Parent: parent,
		Backup: backup,
	}

	op, err := client.CreateBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateBackup failed: %w", err)
	}

	fmt.Fprintf(w, "Backup operation: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1beta4_sqlbackupsservice_backup_create]
