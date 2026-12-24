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

// [START retail_v2_catalogservice_set_default_branch]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
)

// setDefaultBranch sets the default branch for a retail catalog.
func setDefaultBranch(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, branchID string) error {
	client, err := retail.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating catalog client: %w", err)
	}
	defer client.Close()

	catalog := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)
	req := &retailpb.SetDefaultBranchRequest{
		Catalog:  catalog,
		BranchId: branchID,
		Force:    true,
	}

	if err := client.SetDefaultBranch(ctx, req); err != nil {
		return fmt.Errorf("setting default branch to %q for catalog %q in location %q, project %q: %w", branchID, catalogID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Set default branch to %s for catalog %s\n", branchID, catalog)

	return nil
}

// [END retail_v2_catalogservice_set_default_branch]