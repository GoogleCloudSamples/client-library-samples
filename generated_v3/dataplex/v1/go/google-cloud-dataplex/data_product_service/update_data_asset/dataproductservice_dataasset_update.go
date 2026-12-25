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

// [START dataplex_v1_dataproductservice_dataasset_update]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// Use the UpdateDataAsset method.
func updateDataAsset(ctx context.Context, w io.Writer, projectID string, locationID string, dataProductID string, dataAssetID string) error {
	dataAsset := &dataplexpb.DataAsset{
		Name: fmt.Sprintf("projects/%s/locations/%s/dataProducts/%s/dataAssets/%s", projectID, locationID, dataProductID, dataAssetID),
		Labels: map[string]string{
			"env": "test",
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"labels"},
	}

	client, err := dataplex.NewDataProductRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataProductRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.UpdateDataAssetRequest{
		DataAsset:  dataAsset,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateDataAsset(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateDataAsset failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated data asset: %s\n", resp.GetName())
	return nil
}

// [END dataplex_v1_dataproductservice_dataasset_update]