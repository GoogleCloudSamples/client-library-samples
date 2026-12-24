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

// [START retail_v2_productservice_import_products]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// importProducts imports products into a catalog branch using an inline source.
func importProducts(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, branchID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/branches/%s", projectID, locationID, catalogID, branchID)
	inputConfig := &retailpb.ProductInputConfig{
		Source: &retailpb.ProductInputConfig_ProductInlineSource{
			ProductInlineSource: &retailpb.ProductInlineSource{
				Products: []*retailpb.Product{
					{
						Id:         "example-product-id",
						Title:      "Example Product",
						Type:       retailpb.Product_PRIMARY,
						Categories: []string{"Apparel"},
					},
				},
			},
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"title"},
	}

	client, err := retail.NewProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating product client: %w", err)
	}
	defer client.Close()

	req := &retailpb.ImportProductsRequest{
		Parent:      parent,
		InputConfig: inputConfig,
		UpdateMask:  updateMask,
	}

	op, err := client.ImportProducts(ctx, req)
	if err != nil {
		return fmt.Errorf("importing products into branch %q in catalog %q (project %q, location %q): %w", branchID, catalogID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for product import operation into branch %q in catalog %q (project %q, location %q): %w", branchID, catalogID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Import products completed with %d error samples\n", len(resp.GetErrorSamples()))
	return nil
}

// [END retail_v2_productservice_import_products]