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

// [START sqladmin_v1_sqlbackuprunsservice_insert]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// insert creates an on-demand backup for the specified Cloud SQL instance.
func insert(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqlpb.BackupRun{
		Description: "Manual on-demand backup created via sample",
		Type:        sqlpb.SqlBackupRunType_ON_DEMAND,
	}

	client, err := sqladmin.NewSqlBackupRunsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlBackupRunsRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlBackupRunsInsertRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Insert(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Insert failed: %w", err)
	}

	fmt.Fprintf(w, "Backup run operation initiated: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1_sqlbackuprunsservice_insert]