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

// [START firestore_admin_firestoreadmin_usercreds_list]

import (
	"context"
	"fmt"
	"io"
	"time"

	firestore "cloud.google.com/go/firestore/apiv1/admin"
	"cloud.google.com/go/firestore/apiv1/admin/adminpb"
)

// listUserCreds lists the user credentials in a Firestore Enterprise database.
func listUserCreds(ctx context.Context, w io.Writer, projectID string, databaseID string) error {
	parent := fmt.Sprintf("projects/%s/databases/%s", projectID, databaseID)

	client, err := firestore.NewFirestoreAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewFirestoreAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &adminpb.ListUserCredsRequest{
		Parent: parent,
	}

	resp, err := client.ListUserCreds(ctx, req)
	if err != nil {
		return fmt.Errorf("ListUserCreds failed: %w", err)
	}

	for _, cred := range resp.GetUserCreds() {
		fmt.Fprintf(w, "User credential: %s (create_time: %s, state: %s)\n",
			cred.GetName(), cred.GetCreateTime().AsTime().Format(time.RFC3339), cred.GetState())
	}

	return nil
}

// [END firestore_admin_firestoreadmin_usercreds_list]
