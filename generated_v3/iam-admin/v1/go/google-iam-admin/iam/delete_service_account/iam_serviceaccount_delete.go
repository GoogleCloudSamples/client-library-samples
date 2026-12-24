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

// [START iam-admin_v1_iam_serviceaccount_delete]

import (
	"context"
	"fmt"
	"io"

	admin "cloud.google.com/go/iam/admin/apiv1"
	adminpb "cloud.google.com/go/iam/admin/apiv1/adminpb"
)

// deleteServiceAccount deletes an IAM service account in a project.
func deleteServiceAccount(ctx context.Context, w io.Writer, projectID string, serviceAccountID string) error {
	name := fmt.Sprintf("projects/%s/serviceAccounts/%s", projectID, serviceAccountID)

	client, err := admin.NewIamClient(ctx)
	if err != nil {
		return fmt.Errorf("creating IAM client: %w", err)
	}
	defer client.Close()

	req := &adminpb.DeleteServiceAccountRequest{
		Name: name,
	}

	if err := client.DeleteServiceAccount(ctx, req); err != nil {
		return fmt.Errorf("deleting service account %q in project %q: %w", serviceAccountID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted service account: %s\n", name)
	return nil
}

// [END iam-admin_v1_iam_serviceaccount_delete]