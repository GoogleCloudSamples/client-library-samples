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

// [START retail_v2beta_productservice_remove_local_inventories]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2beta"
	retailpb "cloud.google.com/go/retail/apiv2beta/retailpb"
	"google.golang.org/api/option"
)

// removeLocalInventories removes local inventory information from a product.
func removeLocalInventories(ctx context.Context, w io.Writer, productID string, projectID string, locationID string) error {
	product := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/default_branch/products/%s", projectID, locationID, productID)
	placeIDs := []string{"store1"}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-retail.googleapis.com:443", locationID)))
	}

	client, err := retail.NewProductClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating ProductClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.RemoveLocalInventoriesRequest{
		Product:  product,
		PlaceIds: placeIDs,
	}

	op, err := client.RemoveLocalInventories(ctx, req)
	if err != nil {
		return fmt.Errorf("removing local inventories for product %q in project %q, location %q: %w", productID, projectID, locationID, err)
	}

	if _, err := op.Wait(ctx); err != nil {
		// Certain client library versions report an unsupported result type error
		// when an operation completes successfully with an empty response payload.
		if !strings.Contains(err.Error(), "unsupported result type") {
			return fmt.Errorf("waiting for remove local inventories operation for product %q in project %q, location %q: %w", productID, projectID, locationID, err)
		}
	}

	fmt.Fprintf(w, "Removed local inventories for product: %s\n", product)
	return nil
}

// [END retail_v2beta_productservice_remove_local_inventories]