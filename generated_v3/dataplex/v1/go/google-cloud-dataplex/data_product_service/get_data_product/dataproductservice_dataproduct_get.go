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

// [START dataplex_v1_dataproductservice_dataproduct_get]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// getDataProduct retrieves a data product using the GetDataProduct method.
func getDataProduct(ctx context.Context, w io.Writer, locationID string, dataProductID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataProducts/%s", projectID, locationID, dataProductID)

	client, err := dataplex.NewDataProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataProductClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.GetDataProductRequest{
		Name: name,
	}

	dataProduct, err := client.GetDataProduct(ctx, req)
	if err != nil {
		return fmt.Errorf("getting data product %q in project %q and location %q: %w", dataProductID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved data product: %s\n", dataProduct.GetName())
	return nil
}

// [END dataplex_v1_dataproductservice_dataproduct_get]