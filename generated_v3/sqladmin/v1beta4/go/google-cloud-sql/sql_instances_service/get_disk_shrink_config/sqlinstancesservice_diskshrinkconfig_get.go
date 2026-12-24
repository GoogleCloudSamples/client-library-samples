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

// [START sqladmin_v1beta4_sqlinstancesservice_diskshrinkconfig_get]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqlpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// getDiskShrinkConfig retrieves the disk shrink configuration for a Cloud SQL instance.
func getDiskShrinkConfig(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesGetDiskShrinkConfigRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	resp, err := client.GetDiskShrinkConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("GetDiskShrinkConfig: %w", err)
	}

	fmt.Fprintf(w, "Minimal target size: %d GB\n", resp.GetMinimalTargetSizeGb())
	if resp.GetMessage() != "" {
		fmt.Fprintf(w, "Message: %s\n", resp.GetMessage())
	}

	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_diskshrinkconfig_get]
