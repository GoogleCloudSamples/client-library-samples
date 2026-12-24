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

// [START alloydb_v1beta_alloydbadmin_user_create]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	"cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// createUser creates a new database user in an AlloyDB cluster.
func createUser(ctx context.Context, w io.Writer, userID string, projectID string, locationID string, clusterID string) error {
	user := &alloydbpb.User{
		UserType: alloydbpb.User_ALLOYDB_BUILT_IN,
		Password: "example-password-123!",
	}
	parent := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.CreateUserRequest{
		Parent: parent,
		UserId: userID,
		User:   user,
	}

	resp, err := client.CreateUser(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateUser: %w", err)
	}

	fmt.Fprintf(w, "Created user: %s\n", resp.GetName())
	fmt.Fprintf(w, "User Type: %s\n", resp.GetUserType())
	return nil
}

// [END alloydb_v1beta_alloydbadmin_user_create]