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

// [START sqladmin_v1beta4_sqlinstancesservice_insert]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// insert creates a new Cloud SQL instance and waits for the operation to complete.
func insert(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqlpb.DatabaseInstance{
		Name:            instanceID,
		DatabaseVersion: sqlpb.SqlDatabaseVersion_MYSQL_8_0,
		Region:          "us-central1",
		Settings: &sqlpb.Settings{
			Tier: "db-f1-micro",
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesInsertRequest{
		Project: projectID,
		Body:    body,
	}

	op, err := client.Insert(ctx, req)
	if err != nil {
		return fmt.Errorf("Insert failed: %w", err)
	}

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient failed: %w", err)
	}
	defer opsClient.Close()

	// Wait for the instance creation operation to complete.
	for {
		op, err = opsClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.Name,
		})
		if err != nil {
			return fmt.Errorf("Get operation failed: %w", err)
		}
		if op.Status == sqlpb.Operation_DONE {
			if op.Error != nil && len(op.Error.Errors) > 0 {
				return fmt.Errorf("instance creation operation failed: %s", op.Error.Errors[0].Message)
			}
			break
		}

		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(5 * time.Second):
		}
	}

	fmt.Fprintf(w, "Created Cloud SQL instance: %s\n", instanceID)
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_insert]