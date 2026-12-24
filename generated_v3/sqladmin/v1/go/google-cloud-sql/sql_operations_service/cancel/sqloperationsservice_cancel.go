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

// [START sqladmin_v1_sqloperationsservice_cancel]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// cancel requests cancellation of an in-progress Cloud SQL operation.
func cancel(ctx context.Context, w io.Writer, projectID string, operationID string) error {
	client, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("sqladmin.NewSqlOperationsRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlOperationsCancelRequest{
		Project:   projectID,
		Operation: operationID,
	}

	if err := client.Cancel(ctx, req); err != nil {
		return fmt.Errorf("client.Cancel: %w", err)
	}

	fmt.Fprintf(w, "Canceled operation: %s\n", operationID)
	return nil
}

// [END sqladmin_v1_sqloperationsservice_cancel]