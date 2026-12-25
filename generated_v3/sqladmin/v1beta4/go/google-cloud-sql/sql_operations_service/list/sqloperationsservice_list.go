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

// [START sqladmin_v1beta4_sqloperationsservice_list]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqlpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
	"google.golang.org/api/iterator"
)

// list lists Cloud SQL operations for a project, optionally filtered by instance.
func list(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlOperationsListRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	it := client.List(ctx, req)
	for {
		op, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("it.Next: %w", err)
		}
		fmt.Fprintf(w, "Operation %s: status %s, type %s\n", op.GetName(), op.GetStatus(), op.GetOperationType())
	}

	return nil
}

// [END sqladmin_v1beta4_sqloperationsservice_list]
