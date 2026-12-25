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

// [START sqladmin_v1_sqlinstancesservice_patch]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// patch updates settings of an existing Cloud SQL instance.
func patch(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqlpb.DatabaseInstance{
		Settings: &sqlpb.Settings{
			UserLabels: map[string]string{
				"environment": "staging",
			},
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesPatchRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Patch(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Patch: %w", err)
	}

	// Patch is an asynchronous long-running operation; poll until completion.
	if op.GetStatus() == sqlpb.Operation_DONE {
		if opErr := op.GetError(); opErr != nil {
			return fmt.Errorf("patch operation failed: %v", opErr)
		}
	} else {
		opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
		if err != nil {
			return fmt.Errorf("NewSqlOperationsRESTClient: %w", err)
		}
		defer opsClient.Close()

		for {
			opReq := &sqlpb.SqlOperationsGetRequest{
				Project:   projectID,
				Operation: op.GetName(),
			}
			opStatus, err := opsClient.Get(ctx, opReq)
			if err != nil {
				return fmt.Errorf("opsClient.Get: %w", err)
			}
			if opStatus.GetStatus() == sqlpb.Operation_DONE {
				if opErr := opStatus.GetError(); opErr != nil {
					return fmt.Errorf("patch operation failed: %v", opErr)
				}
				break
			}
			select {
			case <-ctx.Done():
				return ctx.Err()
			case <-time.After(5 * time.Second):
			}
		}
	}

	fmt.Fprintf(w, "Successfully patched instance %s\n", instanceID)
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_patch]