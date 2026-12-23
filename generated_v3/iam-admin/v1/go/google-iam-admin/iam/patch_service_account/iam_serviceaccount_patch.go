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

// [START iam-admin_v1_iam_serviceaccount_patch]

import (
	"context"
	"fmt"
	"io"

	admin "cloud.google.com/go/iam/admin/apiv1"
	"cloud.google.com/go/iam/admin/apiv1/adminpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// patchServiceAccount patches an existing service account using the PatchServiceAccount method.
func patchServiceAccount(ctx context.Context, w io.Writer, projectID string, serviceAccountID string) error {
	serviceAccount := &adminpb.ServiceAccount{
		Name:        fmt.Sprintf("projects/%s/serviceAccounts/%s", projectID, serviceAccountID),
		Description: "Updated description for the service account",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := admin.NewIamClient(ctx)
	if err != nil {
		return fmt.Errorf("creating IAM client: %w", err)
	}
	defer client.Close()

	req := &adminpb.PatchServiceAccountRequest{
		ServiceAccount: serviceAccount,
		UpdateMask:     updateMask,
	}

	resp, err := client.PatchServiceAccount(ctx, req)
	if err != nil {
		return fmt.Errorf("patching service account %q in project %q: %w", serviceAccountID, projectID, err)
	}

	fmt.Fprintf(w, "Patched service account: %s\n", resp.GetName())
	return nil
}

// [END iam-admin_v1_iam_serviceaccount_patch]