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

// [START sqladmin_v1beta4_sqlinstancesservice_list]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
	"google.golang.org/api/iterator"
)

// list retrieves and prints Cloud SQL instances in the specified project.
func list(ctx context.Context, w io.Writer, projectID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	pageToken := ""
	for {
		req := &sqlpb.SqlInstancesListRequest{
			Project:   projectID,
			PageToken: pageToken,
		}

		it := client.List(ctx, req)
		if _, err := it.Next(); err != nil && err != iterator.Done {
			return fmt.Errorf("it.Next (project=%s): %w", projectID, err)
		}

		resp, ok := it.Response.(*sqlpb.InstancesListResponse)
		if !ok || resp == nil {
			break
		}

		for _, instance := range resp.GetItems() {
			createTime := "N/A"
			if ct := instance.GetCreateTime(); ct != nil {
				createTime = ct.AsTime().Format(time.RFC3339)
			}
			fmt.Fprintf(w, "Resource ID: %s, Creation Date: %s, DatabaseVersion: %s, Region: %s, State: %s\n",
				instance.GetName(),
				createTime,
				instance.GetDatabaseVersion(),
				instance.GetRegion(),
				instance.GetState(),
			)
		}

		pageToken = resp.GetNextPageToken()
		if pageToken == "" {
			break
		}
	}

	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_list]