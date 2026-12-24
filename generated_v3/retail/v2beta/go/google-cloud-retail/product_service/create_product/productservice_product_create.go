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

// [START retail_v2beta_productservice_product_create]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	retailpb "cloud.google.com/go/retail/apiv2beta/retailpb"
)

// createProduct creates a product in the default branch of a catalog.
func createProduct(ctx context.Context, w io.Writer, projectID string, productID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch", projectID, locationID)
	product := &retailpb.Product{
		Title:        "Sneakers",
		Type:         retailpb.Product_PRIMARY,
		Categories:   []string{"Apparel > Shoes"},
		Availability: retailpb.Product_IN_STOCK,
	}

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ProductClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.CreateProductRequest{
		Parent:    parent,
		Product:   product,
		ProductId: productID,
	}

	resp, err := client.CreateProduct(ctx, req)
	if err != nil {
		return fmt.Errorf("creating product %q in location %q in project %q: %w", productID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created product: %s\n", resp.GetName())

	return nil
}

// [END retail_v2beta_productservice_product_create]