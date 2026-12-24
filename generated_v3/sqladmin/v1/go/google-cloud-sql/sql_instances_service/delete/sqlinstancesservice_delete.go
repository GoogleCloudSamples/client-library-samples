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

// [START sqladmin_v1_sqlinstancesservice_delete]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// delete deletes a Cloud SQL instance in the specified project.
func delete(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesDeleteRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	op, err := client.Delete(ctx, req)
	if err != nil {
		return fmt.Errorf("Delete failed: %w", err)
	}

	// Cloud SQL operations are asynchronous. Poll until the deletion completes.
	if op.GetStatus() != sqlpb.Operation_DONE {
		opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
		if err != nil {
			return fmt.Errorf("NewSqlOperationsRESTClient failed: %w", err)
		}
		defer opsClient.Close()

		for op.GetStatus() != sqlpb.Operation_DONE {
			select {
			case <-ctx.Done():
				return ctx.Err()
			case <-time.After(2 * time.Second):
			}

			opReq := &sqlpb.SqlOperationsGetRequest{
				Project:   projectID,
				Operation: op.GetName(),
			}
			op, err = opsClient.Get(ctx, opReq)
			if err != nil {
				return fmt.Errorf("Get operation failed: %w", err)
			}
		}
	}

	if opErr := op.GetError(); opErr != nil && len(opErr.GetErrors()) > 0 {
		return fmt.Errorf("operation completed with error: %s", opErr.GetErrors()[0].GetMessage())
	}

	fmt.Fprintf(w, "Deleted instance: %s\n", instanceID)
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_delete]
