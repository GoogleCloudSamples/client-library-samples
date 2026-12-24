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

// [START sqladmin_v1beta4_sqlinstancesservice_restart]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// restart initiates a restart operation on a Cloud SQL instance.
func restart(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.SqlInstancesRestartRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	op, err := client.Restart(ctx, req)
	if err != nil {
		return fmt.Errorf("Restart failed: %w", err)
	}

	fmt.Fprintf(w, "Restart operation initiated: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_restart]
