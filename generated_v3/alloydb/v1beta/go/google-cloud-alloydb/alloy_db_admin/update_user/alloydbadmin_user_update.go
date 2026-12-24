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

// [START alloydb_v1beta_alloydbadmin_user_update]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	alloydbpb "cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// Use the UpdateUser method.
func updateUser(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, userID string) error {
	user := &alloydbpb.User{
		Name:          fmt.Sprintf("projects/%s/locations/%s/clusters/%s/users/%s", projectID, locationID, clusterID, userID),
		DatabaseRoles: []string{"alloydbsuperuser"},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"database_roles"},
	}

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.UpdateUserRequest{
		User:       user,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateUser(ctx, req)
	if err != nil {
		return fmt.Errorf("failed to update user: %w", err)
	}

	fmt.Fprintf(w, "Updated user: %s\n", resp.GetName())
	return nil
}

// [END alloydb_v1beta_alloydbadmin_user_update]