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

// [START sqladmin_v1beta4_sqlinstancesservice_start_external_sync]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// startExternalSync starts the external sync operation for a Cloud SQL replica instance.
func startExternalSync(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesStartExternalSyncRequest{
		Project:  projectID,
		Instance: instanceID,
		SyncMode: sqlpb.SqlInstancesVerifyExternalSyncSettingsRequest_ONLINE,
	}

	op, err := client.StartExternalSync(ctx, req)
	if err != nil {
		return fmt.Errorf("StartExternalSync failed: %w", err)
	}

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsClient failed: %w", err)
	}
	defer opsClient.Close()

	// External sync is a long-running operation that requires polling until finished.
	for op.GetStatus() != sqlpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(5 * time.Second):
		}

		op, err = opsClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("SqlOperationsClient.Get failed: %w", err)
		}
	}

	if opErr := op.GetError(); opErr != nil && len(opErr.GetErrors()) > 0 {
		return fmt.Errorf("external sync operation failed: %v", opErr.GetErrors())
	}

	fmt.Fprintf(w, "External sync completed successfully for operation: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_start_external_sync]
