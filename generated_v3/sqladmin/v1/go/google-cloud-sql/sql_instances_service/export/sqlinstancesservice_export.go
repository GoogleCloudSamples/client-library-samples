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

// [START sqladmin_v1_sqlinstancesservice_export]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1"
	"cloud.google.com/go/sql/apiv1/sqlpb"
	"google.golang.org/protobuf/types/known/wrapperspb"
)

// export exports data from a Cloud SQL instance to a Cloud Storage bucket.
func export(ctx context.Context, w io.Writer, projectID string, instanceID string, bucketName string) error {
	body := &sqlpb.InstancesExportRequest{
		ExportContext: &sqlpb.ExportContext{
			Uri:      fmt.Sprintf("gs://%s/sqldump.sql.gz", bucketName),
			FileType: sqlpb.SqlFileType_SQL,
			Offload:  wrapperspb.Bool(false),
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesExportRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Export(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Export: %w", err)
	}

	operationsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient: %w", err)
	}
	defer operationsClient.Close()

	// Wait for the long-running export operation to finish.
	for op.GetStatus() != sqlpb.Operation_DONE {
		time.Sleep(5 * time.Second)
		op, err = operationsClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("operationsClient.Get: %w", err)
		}
	}

	if op.GetError() != nil && len(op.GetError().GetErrors()) > 0 {
		return fmt.Errorf("export operation failed: %v", op.GetError())
	}

	fmt.Fprintf(w, "Operation Name: %s\n", op.GetName())
	fmt.Fprintf(w, "Operation Type: %s\n", op.GetOperationType())
	fmt.Fprintf(w, "Status: %s\n", op.GetStatus())
	fmt.Fprintf(w, "Target ID: %s\n", op.GetTargetId())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_export]