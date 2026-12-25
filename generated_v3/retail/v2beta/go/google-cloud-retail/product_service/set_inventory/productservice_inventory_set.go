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

// [START retail_v2beta_productservice_set_inventory]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2beta"
	"cloud.google.com/go/retail/apiv2beta/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// setInventory updates the inventory information for an existing product.
func setInventory(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, branchID string, productID string) error {
	productName := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/branches/%s/products/%s", projectID, locationID, catalogID, branchID, productID)
	inventory := &retailpb.Product{
		Name: productName,
		PriceInfo: &retailpb.PriceInfo{
			CurrencyCode:  "USD",
			Price:         30.0,
			OriginalPrice: 40.0,
		},
	}
	setMask := &fieldmaskpb.FieldMask{
		Paths: []string{"price_info"},
	}

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating product client: %w", err)
	}
	defer client.Close()

	req := &retailpb.SetInventoryRequest{
		Inventory: inventory,
		SetMask:   setMask,
	}

	op, err := client.SetInventory(ctx, req)
	if err != nil {
		return fmt.Errorf("setting inventory for product %q in branch %q, catalog %q, location %q, project %q: %w", productID, branchID, catalogID, locationID, projectID, err)
	}

	if _, err := op.Wait(ctx); err != nil {
		// SetInventory operations can complete with an empty response payload,
		// which the client library unmarshaler reports as an unsupported result type error.
		if !strings.Contains(err.Error(), "unsupported result type") {
			return fmt.Errorf("waiting for inventory update for product %q in branch %q, catalog %q, location %q, project %q: %w", productID, branchID, catalogID, locationID, projectID, err)
		}
	}

	fmt.Fprintf(w, "Set inventory for product: %s\n", productName)

	return nil
}

// [END retail_v2beta_productservice_set_inventory]