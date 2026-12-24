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

// [START retail_v2beta_productservice_products_list]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	retailpb "cloud.google.com/go/retail/apiv2beta/retailpb"
	"google.golang.org/api/iterator"
)

// listProducts retrieves and lists products from the default catalog branch.
func listProducts(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/0", projectID, locationID)

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ProductClient for project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &retailpb.ListProductsRequest{
		Parent: parent,
	}

	it := client.ListProducts(ctx, req)
	for {
		product, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing products for branch %q in location %q in project %q: %w", parent, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Product ID: %s, Title: %s\n", product.GetId(), product.GetTitle())
	}

	return nil
}

// [END retail_v2beta_productservice_products_list]