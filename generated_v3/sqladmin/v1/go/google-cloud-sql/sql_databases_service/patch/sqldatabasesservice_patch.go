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

// [START sqladmin_v1_sqldatabasesservice_patch]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqladminpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// patch updates an existing Cloud SQL database.
func patch(ctx context.Context, w io.Writer, projectID string, instanceID string, databaseID string) error {
	database := &sqladminpb.Database{
		Name:      databaseID,
		Charset:   "utf8mb4",
		Collation: "utf8mb4_general_ci",
	}

	client, err := sqladmin.NewSqlDatabasesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlDatabasesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.SqlDatabasesUpdateRequest{
		Project:  projectID,
		Instance: instanceID,
		Database: databaseID,
		Body:     database,
	}

	op, err := client.Patch(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Patch failed (project=%s, instance=%s, database=%s): %w", projectID, instanceID, databaseID, err)
	}

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient failed: %w", err)
	}
	defer opsClient.Close()

	// Wait for the long-running database patch operation to complete.
	opStatus := op
	for opStatus.GetStatus() != sqladminpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(time.Second):
		}
		opStatus, err = opsClient.Get(ctx, &sqladminpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("opsClient.Get failed (project=%s, operation=%s): %w", projectID, op.GetName(), err)
		}
	}
	if opErr := opStatus.GetError(); opErr != nil && len(opErr.GetErrors()) > 0 {
		return fmt.Errorf("operation failed (project=%s, instance=%s, database=%s): %v", projectID, instanceID, databaseID, opErr.GetErrors())
	}

	fmt.Fprintf(w, "Successfully updated database %s in instance %s\n", databaseID, instanceID)
	return nil
}

// [END sqladmin_v1_sqldatabasesservice_patch]
