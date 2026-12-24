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

// [START retail_v2beta_productservice_add_local_inventories]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2beta"
	"cloud.google.com/go/retail/apiv2beta/retailpb"
)

// addLocalInventories adds local inventory data to a product.
func addLocalInventories(ctx context.Context, w io.Writer, productID string, projectID string, locationID string) error {
	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating retail product client: %w", err)
	}
	defer client.Close()

	product := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s", projectID, locationID, productID)

	localInventories := []*retailpb.LocalInventory{
		{
			PlaceId: "store1",
			PriceInfo: &retailpb.PriceInfo{
				CurrencyCode: "USD",
				Price:        30.0,
			},
			FulfillmentTypes: []string{"pickup-in-store"},
		},
	}

	req := &retailpb.AddLocalInventoriesRequest{
		Product:          product,
		LocalInventories: localInventories,
	}

	op, err := client.AddLocalInventories(ctx, req)
	if err != nil {
		return fmt.Errorf("adding local inventories to product %q in project %q, location %q: %w", productID, projectID, locationID, err)
	}

	// AddLocalInventories initiates an asynchronous operation.
	if _, err := op.Wait(ctx); err != nil {
		// When the operation completes with an empty response payload, the SDK
		// can return "unsupported result type <nil>: <nil>".
		if !op.Done() || !strings.Contains(err.Error(), "unsupported result type <nil>") {
			return fmt.Errorf("waiting for add local inventories operation on product %q in project %q, location %q: %w", productID, projectID, locationID, err)
		}
	}

	fmt.Fprintf(w, "Added local inventories to product: %s\n", product)
	return nil
}

// [END retail_v2beta_productservice_add_local_inventories]