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

// [START retail_v2_productservice_set_inventory]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
	"google.golang.org/protobuf/types/known/timestamppb"
)

// setInventory sets the inventory information for a product.
func setInventory(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, branchID string, productID string) error {
	inventory := &retailpb.Product{
		Name: fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/branches/%s/products/%s",
			projectID, locationID, catalogID, branchID, productID),
		Availability: retailpb.Product_IN_STOCK,
	}

	setMask := &fieldmaskpb.FieldMask{
		Paths: []string{"availability"},
	}

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating product client for project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &retailpb.SetInventoryRequest{
		Inventory:    inventory,
		SetMask:      setMask,
		SetTime:      timestamppb.Now(),
		AllowMissing: true,
	}

	op, err := client.SetInventory(ctx, req)
	if err != nil {
		return fmt.Errorf("setting inventory for product %q in project %q, location %q: %w", productID, projectID, locationID, err)
	}

	// The Retail API operation completes without a result payload when setting inventory,
	// which causes the long-running operation poller to report an unsupported nil result type.
	if _, err := op.Wait(ctx); err != nil && !strings.Contains(err.Error(), "unsupported result type") {
		return fmt.Errorf("waiting for set inventory for product %q in project %q, location %q: %w", productID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Set inventory for product %s\n", productID)

	return nil
}

// [END retail_v2_productservice_set_inventory]