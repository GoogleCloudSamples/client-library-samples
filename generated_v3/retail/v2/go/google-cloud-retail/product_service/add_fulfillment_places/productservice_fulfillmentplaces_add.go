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

// [START retail_v2_productservice_add_fulfillment_places]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
)

// addFulfillmentPlaces adds fulfillment place IDs to an existing product.
func addFulfillmentPlaces(ctx context.Context, w io.Writer, productID string, projectID string, locationID string) error {
	product := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s", projectID, locationID, productID)
	placeIDs := []string{"store0", "store1"}
	fulfillmentType := "pickup-in-store"

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating product client: %w", err)
	}
	defer client.Close()

	req := &retailpb.AddFulfillmentPlacesRequest{
		Product:  product,
		Type:     fulfillmentType,
		PlaceIds: placeIDs,
	}

	op, err := client.AddFulfillmentPlaces(ctx, req)
	if err != nil {
		return fmt.Errorf("adding fulfillment places to product %q in project %q, location %q: %w", productID, projectID, locationID, err)
	}

	// The Retail API returns an empty response payload upon completion, which the client library
	// surfaces as an unsupported result type error when the operation finishes successfully.
	if _, err := op.Wait(ctx); err != nil && !strings.Contains(err.Error(), "unsupported result type") {
		return fmt.Errorf("waiting for adding fulfillment places to product %q in project %q, location %q: %w", productID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Added fulfillment places to product: %s\n", product)

	return nil
}

// [END retail_v2_productservice_add_fulfillment_places]