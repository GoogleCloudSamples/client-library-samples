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

// [START sqladmin_v1beta4_sqldatabasesservice_update]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// update modifies an existing SQL database resource within a Cloud SQL instance.
func update(ctx context.Context, w io.Writer, projectID string, instanceID string, databaseID string) error {
	client, err := sqladmin.NewSqlDatabasesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlDatabasesRESTClient: %w", err)
	}
	defer client.Close()

	// Retrieve the database to preserve existing resource metadata such as etag.
	database, err := client.Get(ctx, &sqlpb.SqlDatabasesGetRequest{
		Project:  projectID,
		Instance: instanceID,
		Database: databaseID,
	})
	if err != nil {
		return fmt.Errorf("client.Get: %w", err)
	}

	// Update mutable configuration settings.
	database.Charset = "utf8mb4"
	database.Collation = "utf8mb4_unicode_ci"

	req := &sqlpb.SqlDatabasesUpdateRequest{
		Project:  projectID,
		Instance: instanceID,
		Database: databaseID,
		Body:     database,
	}

	op, err := client.Update(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Update: %w", err)
	}

	fmt.Fprintf(w, "Updated database %s. Operation: %s\n", databaseID, op.GetName())
	return nil
}

// [END sqladmin_v1beta4_sqldatabasesservice_update]
