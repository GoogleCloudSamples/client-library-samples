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

// [START retail_v2alpha_productservice_add_fulfillment_places]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2alpha"
	"cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// addFulfillmentPlaces increments the fulfillment place IDs for an existing product.
func addFulfillmentPlaces(ctx context.Context, w io.Writer, productID string, projectID string, locationID string) error {
	placeIDs := []string{"store0", "store1"}
	product := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s", projectID, locationID, productID)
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
		return fmt.Errorf("adding fulfillment places for product %q in project %q, location %q: %w", productID, projectID, locationID, err)
	}

	if _, err := op.Wait(ctx); err != nil {
		// The Retail API operation completes with an empty response payload,
		// which the Go client library reports as "unsupported result type <nil>: <nil>".
		if !op.Done() || !strings.Contains(err.Error(), "unsupported result type") {
			return fmt.Errorf("waiting for add fulfillment places operation for product %q in project %q, location %q: %w", productID, projectID, locationID, err)
		}
	}

	fmt.Fprintf(w, "Added fulfillment places to product: %s\n", product)

	return nil
}

// [END retail_v2alpha_productservice_add_fulfillment_places]