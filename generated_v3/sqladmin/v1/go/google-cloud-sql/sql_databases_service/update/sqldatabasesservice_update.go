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

// [START sqladmin_v1_sqldatabasesservice_update]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// update modifies database configuration on a Cloud SQL instance.
func update(ctx context.Context, w io.Writer, projectID string, instanceID string, databaseID string) error {
	client, err := sqladmin.NewSqlDatabasesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("sqladmin.NewSqlDatabasesRESTClient: %w", err)
	}
	defer client.Close()

	operationsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("sqladmin.NewSqlOperationsRESTClient: %w", err)
	}
	defer operationsClient.Close()

	// Retrieve the current Database resource to perform a read-modify-write flow.
	body, err := client.Get(ctx, &sqlpb.SqlDatabasesGetRequest{
		Project:  projectID,
		Instance: instanceID,
		Database: databaseID,
	})
	if err != nil {
		return fmt.Errorf("client.Get: %w", err)
	}

	// Update a mutable attribute while preserving existing configuration.
	body.Collation = "utf8_general_ci"

	req := &sqlpb.SqlDatabasesUpdateRequest{
		Project:  projectID,
		Instance: instanceID,
		Database: databaseID,
		Body:     body,
	}

	op, err := client.Update(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Update: %w", err)
	}

	// Cloud SQL updates return an Operation; poll until completion.
	for op.GetStatus() != sqlpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(500 * time.Millisecond):
		}

		op, err = operationsClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("operationsClient.Get: %w", err)
		}
	}

	if opErr := op.GetError(); opErr != nil && len(opErr.GetErrors()) > 0 {
		return fmt.Errorf("operation failed: %v", opErr.GetErrors())
	}

	fmt.Fprintf(w, "Updated database %s on instance %s\n", databaseID, instanceID)
	return nil
}

// [END sqladmin_v1_sqldatabasesservice_update]
