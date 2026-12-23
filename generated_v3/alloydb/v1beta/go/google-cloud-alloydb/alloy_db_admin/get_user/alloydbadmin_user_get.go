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

// [START alloydb_v1beta_alloydbadmin_user_get]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	alloydbpb "cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// getUser retrieves a specified user in an AlloyDB cluster.
func getUser(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, userID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/clusters/%s/users/%s", projectID, locationID, clusterID, userID)

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.GetUserRequest{
		Name: name,
	}

	user, err := client.GetUser(ctx, req)
	if err != nil {
		return fmt.Errorf("GetUser failed: %w", err)
	}

	fmt.Fprintf(w, "Database Roles: %v\n", user.GetDatabaseRoles())
	fmt.Fprintf(w, "Resource ID: %s\n", user.GetName())
	fmt.Fprintf(w, "User Type: %v\n", user.GetUserType())
	return nil
}

// [END alloydb_v1beta_alloydbadmin_user_get]