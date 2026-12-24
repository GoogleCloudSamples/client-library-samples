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

// [START retail_v2alpha_productservice_add_local_inventories]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2alpha"
	"cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// addLocalInventories adds local inventory information to an existing product.
func addLocalInventories(ctx context.Context, w io.Writer, productID string, projectID string, locationID string) error {
	product := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s", projectID, locationID, productID)
	localInventories := []*retailpb.LocalInventory{
		{
			PlaceId: "store1",
			PriceInfo: &retailpb.PriceInfo{
				CurrencyCode: "USD",
				Price:        15.0,
			},
			Attributes: map[string]*retailpb.CustomAttribute{
				"availability": {
					Text: []string{retailpb.Product_IN_STOCK.String()},
				},
			},
		},
	}

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating product client: %w", err)
	}
	defer client.Close()

	req := &retailpb.AddLocalInventoriesRequest{
		Product:          product,
		LocalInventories: localInventories,
	}

	op, err := client.AddLocalInventories(ctx, req)
	if err != nil {
		return fmt.Errorf("adding local inventories to product %q in project %q, location %q: %w", productID, projectID, locationID, err)
	}

	// The Retail API returns an empty response upon successful completion, which GAPIC interprets as an unsupported nil result type.
	if _, err := op.Wait(ctx); err != nil && !strings.Contains(err.Error(), "unsupported result type") {
		return fmt.Errorf("waiting for local inventories to be added to product %q in project %q, location %q: %w", productID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Added local inventories to product: %s\n", product)
	return nil
}

// [END retail_v2alpha_productservice_add_local_inventories]