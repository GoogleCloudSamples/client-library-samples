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

// [START accessapproval_v1_accessapproval_accessapprovalsettings_delete]

import (
	"context"
	"fmt"
	"io"

	accessapproval "cloud.google.com/go/accessapproval/apiv1"
	accessapprovalpb "cloud.google.com/go/accessapproval/apiv1/accessapprovalpb"
)

// deleteAccessApprovalSettings deletes the Access Approval settings for a project.
func deleteAccessApprovalSettings(ctx context.Context, w io.Writer, projectID string) error {
	name := fmt.Sprintf("projects/%s/accessApprovalSettings", projectID)

	client, err := accessapproval.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &accessapprovalpb.DeleteAccessApprovalSettingsMessage{
		Name: name,
	}

	if err := client.DeleteAccessApprovalSettings(ctx, req); err != nil {
		return fmt.Errorf("DeleteAccessApprovalSettings: %w", err)
	}

	fmt.Fprintf(w, "Deleted Access Approval settings for: %s\n", name)
	return nil
}

// [END accessapproval_v1_accessapproval_accessapprovalsettings_delete]