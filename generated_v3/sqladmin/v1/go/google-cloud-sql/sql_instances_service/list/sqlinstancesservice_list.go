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

// [START sqladmin_v1_sqlinstancesservice_list]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
	"google.golang.org/api/iterator"
)

// list lists Cloud SQL instances in the specified project.
func list(ctx context.Context, w io.Writer, projectID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesListRequest{
		Project: projectID,
	}

	it := client.List(ctx, req)
	var lastResp *sqlpb.InstancesListResponse
	for {
		_, err := it.Next()
		if resp, ok := it.Response.(*sqlpb.InstancesListResponse); ok && resp != nil && resp != lastResp {
			lastResp = resp
			for _, instance := range resp.GetItems() {
				fmt.Fprintf(w, "Instance: %s\n", instance.GetName())
			}
		}
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("it.Next: %w", err)
		}
	}

	return nil
}

// [END sqladmin_v1_sqlinstancesservice_list]
