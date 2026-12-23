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

// [START sqladmin_v1beta4_sqlinstancesservice_import]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqlpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// importInstance imports data into a Cloud SQL instance from a Cloud Storage bucket.
func importInstance(ctx context.Context, w io.Writer, projectID string, instanceID string, importURI string) error {
	body := &sqlpb.InstancesImportRequest{
		ImportContext: &sqlpb.ImportContext{
			Uri:      importURI,
			Database: "example-database",
			FileType: sqlpb.SqlFileType_SQL,
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed (project=%s, instance=%s): %w", projectID, instanceID, err)
	}
	defer client.Close()

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient failed (project=%s, instance=%s): %w", projectID, instanceID, err)
	}
	defer opsClient.Close()

	req := &sqlpb.SqlInstancesImportRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Import(ctx, req)
	if err != nil {
		return fmt.Errorf("Import failed (project=%s, instance=%s): %w", projectID, instanceID, err)
	}

	for op.GetStatus() != sqlpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return fmt.Errorf("context canceled waiting for import (project=%s, instance=%s, operation=%s): %w", projectID, instanceID, op.GetName(), ctx.Err())
		case <-time.After(5 * time.Second):
		}
		op, err = opsClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("SqlOperationsClient.Get failed (project=%s, instance=%s, operation=%s): %w", projectID, instanceID, op.GetName(), err)
		}
	}

	if op.GetError() != nil && len(op.GetError().GetErrors()) > 0 {
		return fmt.Errorf("import operation failed (project=%s, instance=%s, operation=%s): %v", projectID, instanceID, op.GetName(), op.GetError().GetErrors())
	}

	fmt.Fprintf(w, "Operation Name: %s\n", op.GetName())
	fmt.Fprintf(w, "Operation Type: %s\n", op.GetOperationType())
	fmt.Fprintf(w, "Status: %s\n", op.GetStatus())
	fmt.Fprintf(w, "Target ID: %s\n", op.GetTargetId())
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_import]
