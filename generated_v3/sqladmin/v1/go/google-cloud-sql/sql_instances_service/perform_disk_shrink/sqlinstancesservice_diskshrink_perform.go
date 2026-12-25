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

// [START sqladmin_v1_sqlinstancesservice_perform_disk_shrink]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	"cloud.google.com/go/sql/apiv1/sqlpb"
)

// performDiskShrink initiates a disk shrink operation for a Cloud SQL instance.
func performDiskShrink(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	// Minimal target size must be determined via GetDiskShrinkConfig prior to execution.
	body := &sqlpb.PerformDiskShrinkContext{
		TargetSizeGb: 100,
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesPerformDiskShrinkRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.PerformDiskShrink(ctx, req)
	if err != nil {
		return fmt.Errorf("PerformDiskShrink failed: %w", err)
	}

	fmt.Fprintf(w, "Perform disk shrink operation initiated: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_perform_disk_shrink]