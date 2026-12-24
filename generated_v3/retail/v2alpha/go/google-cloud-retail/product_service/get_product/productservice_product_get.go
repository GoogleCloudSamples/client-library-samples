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

// [START retail_v2alpha_productservice_product_get]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// getProduct retrieves a product from the catalog.
func getProduct(ctx context.Context, w io.Writer, productID string, projectID string, locationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s", projectID, locationID, productID)

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ProductClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.GetProductRequest{
		Name: name,
	}

	product, err := client.GetProduct(ctx, req)
	if err != nil {
		return fmt.Errorf("getting product %q in location %q project %q: %w", productID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved product: %s\n", product.GetName())

	return nil
}

// [END retail_v2alpha_productservice_product_get]