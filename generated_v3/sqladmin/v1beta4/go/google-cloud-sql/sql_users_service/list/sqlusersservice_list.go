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

// [START sqladmin_v1beta4_sqlusersservice_list]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqlpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// list retrieves and prints database users for the specified Cloud SQL instance.
func list(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlUsersRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("sqladmin.NewSqlUsersRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlUsersListRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	resp, err := client.List(ctx, req)
	if err != nil {
		return fmt.Errorf("client.List: %w", err)
	}

	for _, user := range resp.GetItems() {
		fmt.Fprintf(w, "User: %s, Host: %s\n", user.GetName(), user.GetHost())
	}

	return nil
}

// [END sqladmin_v1beta4_sqlusersservice_list]
