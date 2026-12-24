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

// [START alloydb_v1_alloydbadmin_execute_sql]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1"
	"cloud.google.com/go/alloydb/apiv1/alloydbpb"
)

// executeSql executes a SQL statement on a specified AlloyDB instance.
func executeSql(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, instanceID string) error {
	database := "postgres"
	instance := fmt.Sprintf("projects/%s/locations/%s/clusters/%s/instances/%s", projectID, locationID, clusterID, instanceID)
	sqlStatement := "SELECT 1;"

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.ExecuteSqlRequest{
		Instance:     instance,
		Database:     database,
		SqlStatement: sqlStatement,
	}

	resp, err := client.ExecuteSql(ctx, req)
	if err != nil {
		return fmt.Errorf("ExecuteSql failed: %w", err)
	}

	fmt.Fprintf(w, "SQL statement executed successfully. Returned %d result set(s).\n", len(resp.GetSqlResults()))
	for i, result := range resp.GetSqlResults() {
		fmt.Fprintf(w, "Result set %d returned %d row(s).\n", i+1, len(result.GetRows()))
	}

	return nil
}

// [END alloydb_v1_alloydbadmin_execute_sql]
