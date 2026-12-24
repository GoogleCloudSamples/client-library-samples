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

// [START firestore_admin_firestoreadmin_enable_user_creds]

import (
	"context"
	"fmt"
	"io"

	firestore "cloud.google.com/go/firestore/apiv1/admin"
	"cloud.google.com/go/firestore/apiv1/admin/adminpb"
)

// enableUserCreds enables user credentials for the specified Cloud Firestore database.
func enableUserCreds(ctx context.Context, w io.Writer, projectID string, databaseID string, userCredsID string) error {
	client, err := firestore.NewFirestoreAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewFirestoreAdminClient: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/databases/%s/userCreds/%s", projectID, databaseID, userCredsID)

	req := &adminpb.EnableUserCredsRequest{
		Name: name,
	}

	resp, err := client.EnableUserCreds(ctx, req)
	if err != nil {
		return fmt.Errorf("EnableUserCreds: %w", err)
	}

	fmt.Fprintf(w, "Enabled user credentials: %s\n", resp.GetName())
	return nil
}

// [END firestore_admin_firestoreadmin_enable_user_creds]