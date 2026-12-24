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

// [START retail_v2_productservice_purge_products]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2"
	retailpb "cloud.google.com/go/retail/apiv2/retailpb"
)

// Use the PurgeProducts method.
func purgeProducts(ctx context.Context, w io.Writer, projectID string, catalogID string, branchID string) error {
	filter := "*"
	parent := fmt.Sprintf("projects/%s/locations/global/catalogs/%s/branches/%s", projectID, catalogID, branchID)
	force := true

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ProductClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.PurgeProductsRequest{
		Parent: parent,
		Filter: filter,
		Force:  force,
	}

	op, err := client.PurgeProducts(ctx, req)
	if err != nil {
		return fmt.Errorf("purging products in parent %q (project %q, catalog %q, branch %q): %w", parent, projectID, catalogID, branchID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for purge products operation in parent %q (project %q, catalog %q, branch %q): %w", parent, projectID, catalogID, branchID, err)
	}

	fmt.Fprintf(w, "Purged products count: %d\n", resp.GetPurgeCount())

	return nil
}

// [END retail_v2_productservice_purge_products]