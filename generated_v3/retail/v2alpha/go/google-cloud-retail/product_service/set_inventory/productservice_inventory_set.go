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

// [START retail_v2alpha_productservice_set_inventory]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// setInventory updates inventory attributes for an existing product.
func setInventory(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, branchID string, productID string) error {
	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ProductClient: %w", err)
	}
	defer client.Close()

	productName := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/branches/%s/products/%s", projectID, locationID, catalogID, branchID, productID)

	inventory := &retailpb.Product{
		Name:         productName,
		Availability: retailpb.Product_IN_STOCK,
	}
	setMask := &fieldmaskpb.FieldMask{
		Paths: []string{"availability"},
	}

	req := &retailpb.SetInventoryRequest{
		Inventory: inventory,
		SetMask:   setMask,
	}

	op, err := client.SetInventory(ctx, req)
	if err != nil {
		return fmt.Errorf("setting inventory for product %q in location %q, project %q: %w", productID, locationID, projectID, err)
	}

	if _, err := op.Wait(ctx); err != nil {
		// SetInventory returns an empty response on completion, which the client library
		// can report as an unsupported nil result type even when the operation succeeds.
		if !strings.Contains(err.Error(), "unsupported result type") {
			return fmt.Errorf("waiting for inventory update on product %q in location %q, project %q: %w", productID, locationID, projectID, err)
		}
	}

	fmt.Fprintf(w, "Updated inventory for product: %s\n", productID)
	return nil
}

// [END retail_v2alpha_productservice_set_inventory]