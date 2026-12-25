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

// [START retail_v2_productservice_remove_fulfillment_places]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
)

// removeFulfillmentPlaces removes fulfillment places from a product.
func removeFulfillmentPlaces(ctx context.Context, w io.Writer, productID string, projectID string, locationID string) error {
	placeIDs := "store100"
	product := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s", projectID, locationID, productID)
	fulfillmentType := "pickup-in-store"

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ProductClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.RemoveFulfillmentPlacesRequest{
		Product:  product,
		Type:     fulfillmentType,
		PlaceIds: []string{placeIDs},
	}

	op, err := client.RemoveFulfillmentPlaces(ctx, req)
	if err != nil {
		return fmt.Errorf("removing fulfillment places for product %q in project %q location %q: %w", productID, projectID, locationID, err)
	}

	_, err = op.Wait(ctx)
	// Retail API operations may complete with an empty response payload, which the
	// longrunning client surfaces as "unsupported result type <nil>: <nil>".
	if err != nil && !strings.Contains(err.Error(), "unsupported result type") {
		return fmt.Errorf("waiting for remove fulfillment places operation on product %q in project %q location %q: %w", productID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Removed fulfillment places for product %s\n", product)

	return nil
}

// [END retail_v2_productservice_remove_fulfillment_places]