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

// [START retail_v2beta_productservice_product_delete]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	retailpb "cloud.google.com/go/retail/apiv2beta/retailpb"
)

// deleteProduct deletes a product from a catalog branch.
func deleteProduct(ctx context.Context, w io.Writer, productID string, projectID string, locationID string, catalogID string, branchID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/branches/%s/products/%s", projectID, locationID, catalogID, branchID, productID)

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ProductClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.DeleteProductRequest{
		Name: name,
	}

	if err := client.DeleteProduct(ctx, req); err != nil {
		return fmt.Errorf("deleting product %q in location %q of project %q: %w", productID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted product: %s\n", name)

	return nil
}

// [END retail_v2beta_productservice_product_delete]