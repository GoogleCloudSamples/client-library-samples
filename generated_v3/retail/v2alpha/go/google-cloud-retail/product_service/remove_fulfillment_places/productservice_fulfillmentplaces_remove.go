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

// [START retail_v2alpha_productservice_remove_fulfillment_places]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2alpha"
	"cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// removeFulfillmentPlaces removes fulfillment place IDs from a product.
func removeFulfillmentPlaces(ctx context.Context, w io.Writer, productID string, projectID string, locationID string) error {
	product := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s", projectID, locationID, productID)
	fulfillmentType := "pickup-in-store"
	placeIDs := []string{"store1"}

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating product client: %w", err)
	}
	defer client.Close()

	req := &retailpb.RemoveFulfillmentPlacesRequest{
		Product:  product,
		Type:     fulfillmentType,
		PlaceIds: placeIDs,
	}

	op, err := client.RemoveFulfillmentPlaces(ctx, req)
	if err != nil {
		return fmt.Errorf("removing fulfillment places for product %q in location %q project %q: %w", productID, locationID, projectID, err)
	}

	// RemoveFulfillmentPlaces yields an empty response message upon completion,
	// which client LRO polling surfaces as an unsupported result type.
	if _, err := op.Wait(ctx); err != nil && !strings.Contains(err.Error(), "unsupported result type") {
		return fmt.Errorf("waiting for remove fulfillment places operation for product %q in location %q project %q: %w", productID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Removed fulfillment places for product: %s\n", product)
	return nil
}

// [END retail_v2alpha_productservice_remove_fulfillment_places]