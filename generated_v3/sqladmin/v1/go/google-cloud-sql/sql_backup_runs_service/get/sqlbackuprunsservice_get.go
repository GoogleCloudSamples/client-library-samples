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

// [START sqladmin_v1_sqlbackuprunsservice_get]

import (
	"context"
	"fmt"
	"io"
	"strconv"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// Use the Get method.
func get(ctx context.Context, w io.Writer, projectID string, instanceID string, backupRunID string) error {
	client, err := sqladmin.NewSqlBackupRunsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlBackupRunsRESTClient failed: %v", err)
	}
	defer client.Close()

	id, err := strconv.ParseInt(backupRunID, 10, 64)
	if err != nil {
		return fmt.Errorf("strconv.ParseInt: %w", err)
	}

	req := &sqlpb.SqlBackupRunsGetRequest{
		Project:  projectID,
		Instance: instanceID,
		Id:       id,
	}

	backupRun, err := client.Get(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Get: %w", err)
	}

	fmt.Fprintf(w, "Retrieved backup run %d with status: %s\n", backupRun.GetId(), backupRun.GetStatus())

	return nil
}

// [END sqladmin_v1_sqlbackuprunsservice_get]