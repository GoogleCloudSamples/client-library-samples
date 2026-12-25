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

// [START retail_v2alpha_productservice_product_update]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateProduct updates the description of a product in the specified catalog branch.
func updateProduct(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, branchID string, productID string) error {
	product := &retailpb.Product{
		Name:        fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/branches/%s/products/%s", projectID, locationID, catalogID, branchID, productID),
		Description: "Updated product description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating product client: %w", err)
	}
	defer client.Close()

	req := &retailpb.UpdateProductRequest{
		Product:    product,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateProduct(ctx, req)
	if err != nil {
		return fmt.Errorf("updating product %q in location %q of project %q: %w", productID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated product: %s\n", resp.GetName())

	return nil
}

// [END retail_v2alpha_productservice_product_update]