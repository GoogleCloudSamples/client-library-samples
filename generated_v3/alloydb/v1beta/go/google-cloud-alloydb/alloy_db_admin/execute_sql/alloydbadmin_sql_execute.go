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

// [START alloydb_v1beta_alloydbadmin_execute_sql]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	alloydbpb "cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// executeSql executes a SQL statement on an AlloyDB instance using the AlloyDBAdmin client.
func executeSql(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, instanceID string, password string, user string, database string) error {
	sqlStatement := "SELECT 1;"
	instance := fmt.Sprintf("projects/%s/locations/%s/clusters/%s/instances/%s", projectID, locationID, clusterID, instanceID)

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.ExecuteSqlRequest{
		Instance:     instance,
		Database:     database,
		User:         user,
		SqlStatement: sqlStatement,
		UserCredential: &alloydbpb.ExecuteSqlRequest_Password{
			Password: password,
		},
	}

	resp, err := client.ExecuteSql(ctx, req)
	if err != nil {
		return fmt.Errorf("failed to execute SQL: %w", err)
	}

	fmt.Fprintf(w, "SQL statement executed successfully: %d result(s)\n", len(resp.GetSqlResults()))
	for _, result := range resp.GetSqlResults() {
		for _, row := range result.GetRows() {
			fmt.Fprintf(w, "Row: %v\n", row.GetValues())
		}
	}

	return nil
}

// [END alloydb_v1beta_alloydbadmin_execute_sql]
