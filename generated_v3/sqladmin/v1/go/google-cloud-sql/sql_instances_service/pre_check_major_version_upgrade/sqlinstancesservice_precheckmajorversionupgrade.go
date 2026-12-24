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

// [START sqladmin_v1_sqlinstancesservice_pre_check_major_version_upgrade]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// preCheckMajorVersionUpgrade performs a major version upgrade pre-check on a Cloud SQL instance.
func preCheckMajorVersionUpgrade(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqlpb.InstancesPreCheckMajorVersionUpgradeRequest{
		PreCheckMajorVersionUpgradeContext: &sqlpb.PreCheckMajorVersionUpgradeContext{
			TargetDatabaseVersion: sqlpb.SqlDatabaseVersion_POSTGRES_15,
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	operationsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient failed: %w", err)
	}
	defer operationsClient.Close()

	req := &sqlpb.SqlInstancesPreCheckMajorVersionUpgradeRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.PreCheckMajorVersionUpgrade(ctx, req)
	if err != nil {
		return fmt.Errorf("PreCheckMajorVersionUpgrade failed: %w", err)
	}

	// Poll the operation until completion.
	for op.GetStatus() != sqlpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(2 * time.Second):
		}

		op, err = operationsClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("operationsClient.Get failed: %w", err)
		}
	}

	if opErr := op.GetError(); opErr != nil && len(opErr.GetErrors()) > 0 {
		return fmt.Errorf("pre-check operation completed with errors: %v", opErr.GetErrors())
	}

	fmt.Fprintf(w, "Pre-check major version upgrade completed for instance %s with status: %v\n", instanceID, op.GetStatus())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_pre_check_major_version_upgrade]