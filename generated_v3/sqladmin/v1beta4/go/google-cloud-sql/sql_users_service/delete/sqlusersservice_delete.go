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

// [START sqladmin_v1beta4_sqlusersservice_delete]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// delete removes a database user from a Cloud SQL instance.
func delete(ctx context.Context, w io.Writer, projectID string, instanceID string, userID string, host string) error {
	client, err := sqladmin.NewSqlUsersRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlUsersRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.SqlUsersDeleteRequest{
		Project:  projectID,
		Instance: instanceID,
		Name:     userID,
		Host:     host,
	}

	op, err := client.Delete(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Delete failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted user %s (operation: %s)\n", userID, op.GetName())
	return nil
}

// [END sqladmin_v1beta4_sqlusersservice_delete]
