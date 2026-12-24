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

// [START dataplex_v1_dataplexservice_asset_get]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// getAsset retrieves an asset from a Dataplex lake and zone.
func getAsset(ctx context.Context, w io.Writer, locationID string, lakeID string, zoneID string, assetID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/lakes/%s/zones/%s/assets/%s", projectID, locationID, lakeID, zoneID, assetID)

	client, err := dataplex.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.GetAssetRequest{
		Name: name,
	}

	asset, err := client.GetAsset(ctx, req)
	if err != nil {
		return fmt.Errorf("GetAsset failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved asset: %s\n", asset.GetName())
	return nil
}

// [END dataplex_v1_dataplexservice_asset_get]