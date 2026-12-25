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

// [START sqladmin_v1_sqlinstancesservice_promote_replica]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1"
	"cloud.google.com/go/sql/apiv1/sqlpb"
)

// promoteReplica promotes a Cloud SQL read replica to a standalone primary instance.
func promoteReplica(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("sqladmin.NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("sqladmin.NewSqlOperationsRESTClient: %w", err)
	}
	defer opsClient.Close()

	req := &sqlpb.SqlInstancesPromoteReplicaRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	op, err := client.PromoteReplica(ctx, req)
	if err != nil {
		return fmt.Errorf("client.PromoteReplica: %w", err)
	}

	// PromoteReplica is a long-running operation; poll until it completes.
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
			return fmt.Errorf("opsClient.Get: %w", err)
		}
	}

	if errs := op.GetError(); errs != nil && len(errs.GetErrors()) > 0 {
		return fmt.Errorf("promote replica operation failed: %v", errs.GetErrors())
	}

	fmt.Fprintf(w, "Promoted replica %s to primary instance.\n", instanceID)
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_promote_replica]
