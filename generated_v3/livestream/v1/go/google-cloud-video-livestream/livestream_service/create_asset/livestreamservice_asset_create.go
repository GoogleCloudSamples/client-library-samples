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

// [START livestream_v1_livestreamservice_asset_create]

import (
	"context"
	"fmt"
	"io"

	livestream "cloud.google.com/go/video/livestream/apiv1"
	"cloud.google.com/go/video/livestream/apiv1/livestreampb"
)

// createAsset creates an image asset using the Livestream API.
func createAsset(ctx context.Context, w io.Writer, projectID string, locationID string, assetID string, gcsInputURI string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	asset := &livestreampb.Asset{
		Resource: &livestreampb.Asset_Image{
			Image: &livestreampb.Asset_ImageAsset{
				Uri: gcsInputURI,
			},
		},
	}

	client, err := livestream.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &livestreampb.CreateAssetRequest{
		Parent:  parent,
		AssetId: assetID,
		Asset:   asset,
	}

	op, err := client.CreateAsset(ctx, req)
	if err != nil {
		return fmt.Errorf("creating asset %q in project %q, location %q: %w", assetID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for asset creation %q in project %q, location %q: %w", assetID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created asset: %s\n", resp.GetName())
	return nil
}

// [END livestream_v1_livestreamservice_asset_create]