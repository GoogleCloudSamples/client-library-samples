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

// [START retail_v2alpha_branchservice_branches_list]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// listBranches lists all branches under a Retail catalog.
func listBranches(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)

	client, err := retail.NewBranchClient(ctx)
	if err != nil {
		return fmt.Errorf("creating BranchClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.ListBranchesRequest{
		Parent: parent,
	}

	resp, err := client.ListBranches(ctx, req)
	if err != nil {
		return fmt.Errorf("listing branches in catalog %q (project %q, location %q): %w", catalogID, projectID, locationID, err)
	}

	for _, branch := range resp.GetBranches() {
		fmt.Fprintf(w, "Branch: %s\n", branch.GetName())
	}

	return nil
}

// [END retail_v2alpha_branchservice_branches_list]