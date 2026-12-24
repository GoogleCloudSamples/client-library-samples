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

// [START sqladmin_v1_sqldatabasesservice_get]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	"cloud.google.com/go/sql/apiv1/sqlpb"
)

// get retrieves the definition of a Cloud SQL database.
func get(ctx context.Context, w io.Writer, projectID string, instanceID string, databaseID string) error {
	client, err := sqladmin.NewSqlDatabasesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlDatabasesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlDatabasesGetRequest{
		Project:  projectID,
		Instance: instanceID,
		Database: databaseID,
	}

	database, err := client.Get(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Get failed: %w", err)
	}

	fmt.Fprintf(w, "Database: %s (Charset: %s, Collation: %s)\n", database.GetName(), database.GetCharset(), database.GetCollation())
	return nil
}

// [END sqladmin_v1_sqldatabasesservice_get]