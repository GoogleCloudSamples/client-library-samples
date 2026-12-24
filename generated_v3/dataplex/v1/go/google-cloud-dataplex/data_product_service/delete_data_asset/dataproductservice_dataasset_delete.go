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

// [START dataplex_v1_dataproductservice_dataasset_delete]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// Deletes a data asset from a data product.
func deleteDataAsset(ctx context.Context, w io.Writer, locationID string, dataProductID string, dataAssetID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataProducts/%s/dataAssets/%s", projectID, locationID, dataProductID, dataAssetID)

	client, err := dataplex.NewDataProductRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataProductRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.DeleteDataAssetRequest{
		Name: name,
	}

	op, err := client.DeleteDataAsset(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteDataAsset failed: %w", err)
	}

	// DeleteDataAsset is a long-running operation; wait for completion.
	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted data asset: %s\n", name)
	return nil
}

// [END dataplex_v1_dataproductservice_dataasset_delete]