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

// [START iam-admin_v1_iam_roles_list]

import (
	"context"
	"fmt"
	"io"

	admin "cloud.google.com/go/iam/admin/apiv1"
	"cloud.google.com/go/iam/admin/apiv1/adminpb"
)

// listRoles lists predefined Cloud IAM roles.
func listRoles(ctx context.Context, w io.Writer) error {
	// Set parent to an empty string to list predefined Cloud IAM roles.
	parent := ""

	client, err := admin.NewIamClient(ctx)
	if err != nil {
		return fmt.Errorf("creating IAM client: %w", err)
	}
	defer client.Close()

	req := &adminpb.ListRolesRequest{
		Parent: parent,
	}

	for {
		resp, err := client.ListRoles(ctx, req)
		if err != nil {
			return fmt.Errorf("listing roles for parent %q: %w", parent, err)
		}
		for _, role := range resp.GetRoles() {
			fmt.Fprintf(w, "Role: %s (%s)\n", role.GetName(), role.GetTitle())
		}
		if resp.GetNextPageToken() == "" {
			break
		}
		req.PageToken = resp.GetNextPageToken()
	}

	return nil
}

// [END iam-admin_v1_iam_roles_list]