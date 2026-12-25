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

// [START sqladmin_v1beta4_sqlinstancesservice_truncate_log]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// truncateLog truncates a MySQL table log on an existing Cloud SQL instance.
func truncateLog(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqladminpb.InstancesTruncateLogRequest{
		TruncateLogContext: &sqladminpb.TruncateLogContext{
			LogType: "MYSQL_GENERAL_TABLE",
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.SqlInstancesTruncateLogRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.TruncateLog(ctx, req)
	if err != nil {
		return fmt.Errorf("client.TruncateLog: %w", err)
	}

	fmt.Fprintf(w, "Truncate log operation initiated: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_truncate_log]
