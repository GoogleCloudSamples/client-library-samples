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

// [START sqladmin_v1beta4_sqlinstancesservice_patch]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// patch updates settings of a Cloud SQL instance.
func patch(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	// Construct the updated settings using patch merge semantics.
	body := &sqladminpb.DatabaseInstance{
		Settings: &sqladminpb.Settings{
			UserLabels: map[string]string{
				"env": "test",
			},
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.SqlInstancesPatchRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Patch(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Patch failed: %w", err)
	}

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient failed: %w", err)
	}
	defer opsClient.Close()

	// Wait for the long-running operation to complete.
	for op.GetStatus() != sqladminpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(2 * time.Second):
		}

		op, err = opsClient.Get(ctx, &sqladminpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("opsClient.Get failed: %w", err)
		}
	}

	if errProto := op.GetError(); errProto != nil {
		return fmt.Errorf("operation failed: %v", errProto)
	}

	fmt.Fprintf(w, "Instance %s patched successfully.\n", instanceID)
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_patch]