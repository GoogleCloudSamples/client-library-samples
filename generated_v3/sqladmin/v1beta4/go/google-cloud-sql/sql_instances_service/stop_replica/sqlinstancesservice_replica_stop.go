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

// [START sqladmin_v1beta4_sqlinstancesservice_stop_replica]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// stopReplica stops database replication for a Cloud SQL read replica.
func stopReplica(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.SqlInstancesStopReplicaRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	op, err := client.StopReplica(ctx, req)
	if err != nil {
		return fmt.Errorf("StopReplica failed: %w", err)
	}

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient failed: %w", err)
	}
	defer opsClient.Close()

	// Wait for the long-running operation to complete.
	for op.Status != sqladminpb.Operation_DONE {
		time.Sleep(2 * time.Second)
		op, err = opsClient.Get(ctx, &sqladminpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.Name,
		})
		if err != nil {
			return fmt.Errorf("SqlOperationsClient.Get failed: %w", err)
		}
	}

	if op.Error != nil && len(op.Error.Errors) > 0 {
		return fmt.Errorf("operation failed: %s", op.Error.Errors[0].Message)
	}

	fmt.Fprintf(w, "Successfully stopped replica %s\n", instanceID)
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_stop_replica]
