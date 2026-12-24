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

// [START dataplex_v1_dataproductservice_dataproduct_delete]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// deleteDataProduct deletes an existing data product in Google Cloud Dataplex.
func deleteDataProduct(ctx context.Context, w io.Writer, locationID string, dataProductID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataProducts/%s", projectID, locationID, dataProductID)

	client, err := dataplex.NewDataProductClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataProductClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.DeleteDataProductRequest{
		Name: name,
	}

	op, err := client.DeleteDataProduct(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting data product %q in location %q in project %q: %w", dataProductID, locationID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for data product %q deletion in location %q in project %q: %w", dataProductID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted data product: %s\n", dataProductID)
	return nil
}

// [END dataplex_v1_dataproductservice_dataproduct_delete]