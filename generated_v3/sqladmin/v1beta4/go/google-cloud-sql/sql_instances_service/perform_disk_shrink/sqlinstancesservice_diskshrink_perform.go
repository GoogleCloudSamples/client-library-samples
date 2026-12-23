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

// [START sqladmin_v1beta4_sqlinstancesservice_perform_disk_shrink]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// performDiskShrink initiates and waits for a disk shrink operation on a Cloud SQL instance.
func performDiskShrink(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqlpb.PerformDiskShrinkContext{
		TargetSizeGb: 75,
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient failed: %w", err)
	}
	defer opsClient.Close()

	req := &sqlpb.SqlInstancesPerformDiskShrinkRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.PerformDiskShrink(ctx, req)
	if err != nil {
		return fmt.Errorf("PerformDiskShrink failed: %w", err)
	}

	fmt.Fprintf(w, "Started disk shrink operation: %s\n", op.GetName())

	// Poll until the asynchronous disk shrink operation finishes.
	for {
		op, err = opsClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("opsClient.Get failed: %w", err)
		}

		if op.GetStatus() == sqlpb.Operation_DONE {
			if op.GetError() != nil {
				return fmt.Errorf("disk shrink operation failed: %v", op.GetError())
			}
			break
		}

		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(5 * time.Second):
		}
	}

	fmt.Fprintf(w, "Disk shrink operation completed: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_perform_disk_shrink]
