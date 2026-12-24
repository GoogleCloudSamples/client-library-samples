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

// [START retail_v2_productservice_product_update]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateProduct updates the title of an existing product using an update mask.
func updateProduct(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, branchID string, productID string) error {
	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ProductClient: %w", err)
	}
	defer client.Close()

	product := &retailpb.Product{
		Name:  fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/branches/%s/products/%s", projectID, locationID, catalogID, branchID, productID),
		Title: "Updated Product Title",
	}

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"title"},
	}

	req := &retailpb.UpdateProductRequest{
		Product:    product,
		UpdateMask: updateMask,
	}

	updated, err := client.UpdateProduct(ctx, req)
	if err != nil {
		return fmt.Errorf("updating product %q in project %q, location %q: %w", productID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated product: %s\n", updated.GetName())
	return nil
}

// [END retail_v2_productservice_product_update]