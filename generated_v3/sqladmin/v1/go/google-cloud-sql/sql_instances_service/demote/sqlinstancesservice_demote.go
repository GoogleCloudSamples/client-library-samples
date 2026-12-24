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

// [START sqladmin_v1_sqlinstancesservice_demote]

import (
	"context"
	"fmt"
	"io"
	"time"

	sql "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// demote demotes a Cloud SQL instance to a read replica.
func demote(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqlpb.InstancesDemoteRequest{
		DemoteContext: &sqlpb.DemoteContext{
			SourceRepresentativeInstanceName: "source-primary-instance",
		},
	}

	client, err := sql.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesDemoteRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Demote(ctx, req)
	if err != nil {
		return fmt.Errorf("Demote: %w", err)
	}

	opClient, err := sql.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient: %w", err)
	}
	defer opClient.Close()

	for op.Status != sqlpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(2 * time.Second):
		}
		op, err = opClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.Name,
		})
		if err != nil {
			return fmt.Errorf("opClient.Get: %w", err)
		}
	}
	if op.Error != nil && len(op.Error.Errors) > 0 {
		return fmt.Errorf("demote operation failed: %v", op.Error.Errors)
	}

	fmt.Fprintf(w, "Demoted instance %s to a read replica.\n", instanceID)
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_demote]