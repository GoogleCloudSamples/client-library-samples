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

// [START sqladmin_v1_sqlinstancesservice_switchover]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1"
	"cloud.google.com/go/sql/apiv1/sqlpb"
)

// switchover promotes a Cloud SQL disaster recovery replica to become the new primary instance.
func switchover(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed for project %q, instance %q: %w", projectID, instanceID, err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesSwitchoverRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	op, err := client.Switchover(ctx, req)
	if err != nil {
		return fmt.Errorf("Switchover failed for project %q, instance %q: %w", projectID, instanceID, err)
	}

	if op.GetStatus() != sqlpb.Operation_DONE {
		opName := op.GetName()
		opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
		if err != nil {
			return fmt.Errorf("NewSqlOperationsRESTClient failed for project %q, instance %q: %w", projectID, instanceID, err)
		}
		defer opsClient.Close()

		// Wait for the long-running operation to complete.
		for op.GetStatus() != sqlpb.Operation_DONE {
			select {
			case <-ctx.Done():
				return ctx.Err()
			case <-time.After(5 * time.Second):
			}

			op, err = opsClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
				Project:   projectID,
				Operation: opName,
			})
			if err != nil {
				return fmt.Errorf("failed to get operation %q status for project %q, instance %q: %w", opName, projectID, instanceID, err)
			}
		}
	}

	if opErr := op.GetError(); opErr != nil && len(opErr.GetErrors()) > 0 {
		return fmt.Errorf("switchover operation %q completed with error for project %q, instance %q: %v", op.GetName(), projectID, instanceID, opErr.GetErrors())
	}

	fmt.Fprintf(w, "Instance ID: %s\n", instanceID)
	fmt.Fprintf(w, "Operation Name: %s\n", op.GetName())
	fmt.Fprintf(w, "Operation Status: %s\n", op.GetStatus().String())
	fmt.Fprintf(w, "Operation Type: %s\n", op.GetOperationType().String())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_switchover]