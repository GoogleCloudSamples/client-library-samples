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

// [START dataplex_v1_dataproductservice_dataproduct_update]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateDataProduct updates the description of a Dataplex data product.
func updateDataProduct(ctx context.Context, w io.Writer, projectID string, locationID string, dataProductID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataProducts/%s", projectID, locationID, dataProductID)
	dataProduct := &dataplexpb.DataProduct{
		Name:        name,
		Description: "Updated description for the data product",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := dataplex.NewDataProductRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataProductRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.UpdateDataProductRequest{
		DataProduct: dataProduct,
		UpdateMask:  updateMask,
	}

	op, err := client.UpdateDataProduct(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateDataProduct failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated data product: %s\n", resp.GetName())
	return nil
}

// [END dataplex_v1_dataproductservice_dataproduct_update]