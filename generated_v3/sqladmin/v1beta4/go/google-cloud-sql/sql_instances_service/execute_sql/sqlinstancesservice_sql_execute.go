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

// [START sqladmin_v1beta4_sqlinstancesservice_execute_sql]

import (
	"context"
	"fmt"
	"io"

	sql "cloud.google.com/go/sql/apiv1beta4"
	sqlpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// executeSql runs a SQL statement on a Cloud SQL instance using IAM authentication.
func executeSql(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	// IAM database authentication validates caller identity directly.
	body := &sqlpb.ExecuteSqlPayload{
		Database:     "postgres",
		SqlStatement: "SELECT 1;",
		UserPassword: &sqlpb.ExecuteSqlPayload_AutoIamAuthn{
			AutoIamAuthn: true,
		},
	}

	client, err := sql.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesExecuteSqlRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	resp, err := client.ExecuteSql(ctx, req)
	if err != nil {
		return fmt.Errorf("ExecuteSql(project=%s, instance=%s) failed: %w", projectID, instanceID, err)
	}

	fmt.Fprintf(w, "SQL statement executed successfully: %v\n", resp)
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_execute_sql]