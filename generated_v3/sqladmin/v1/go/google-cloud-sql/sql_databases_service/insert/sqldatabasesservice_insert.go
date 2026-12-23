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

// [START sqladmin_v1_sqldatabasesservice_insert]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// insert creates a new database inside a Cloud SQL instance.
func insert(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	database := &sqlpb.Database{
		Name:      "example-database",
		Charset:   "utf8mb4",
		Collation: "utf8mb4_general_ci",
	}

	client, err := sqladmin.NewSqlDatabasesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlDatabasesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlDatabasesInsertRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     database,
	}

	op, err := client.Insert(ctx, req)
	if err != nil {
		return fmt.Errorf("Insert failed: %w", err)
	}

	fmt.Fprintf(w, "Database creation initiated: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1_sqldatabasesservice_insert]