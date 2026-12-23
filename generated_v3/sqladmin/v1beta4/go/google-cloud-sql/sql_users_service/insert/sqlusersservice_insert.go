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

// [START sqladmin_v1beta4_sqlusersservice_insert]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// insert creates a new database user in the specified Cloud SQL instance.
func insert(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	user := &sqladminpb.User{
		Name:     "example-user",
		Password: "example-password",
		Host:     "%",
	}

	client, err := sqladmin.NewSqlUsersRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlUsersRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.SqlUsersInsertRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     user,
	}

	op, err := client.Insert(ctx, req)
	if err != nil {
		return fmt.Errorf("Insert: %w", err)
	}

	fmt.Fprintf(w, "User %s creation initiated with operation: %s\n", user.GetName(), op.GetName())
	return nil
}

// [END sqladmin_v1beta4_sqlusersservice_insert]