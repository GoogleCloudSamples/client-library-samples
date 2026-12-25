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

// [START migrationcenter_v1_migrationcenter_assets_batchupdate]

import (
	"context"
	"fmt"
	"io"

	migrationcenter "cloud.google.com/go/migrationcenter/apiv1"
	migrationcenterpb "cloud.google.com/go/migrationcenter/apiv1/migrationcenterpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// batchUpdateAssets updates one or more assets in a batch request.
func batchUpdateAssets(ctx context.Context, w io.Writer, projectID string, locationID string, assetID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	requests := []*migrationcenterpb.UpdateAssetRequest{
		{
			UpdateMask: &fieldmaskpb.FieldMask{
				Paths: []string{"labels"},
			},
			Asset: &migrationcenterpb.Asset{
				Name: fmt.Sprintf("%s/assets/%s", parent, assetID),
				Labels: map[string]string{
					"env": "staging",
				},
			},
		},
	}

	client, err := migrationcenter.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &migrationcenterpb.BatchUpdateAssetsRequest{
		Parent:   parent,
		Requests: requests,
	}

	resp, err := client.BatchUpdateAssets(ctx, req)
	if err != nil {
		return fmt.Errorf("BatchUpdateAssets failed: %w", err)
	}

	for _, asset := range resp.GetAssets() {
		fmt.Fprintf(w, "Updated asset: %s\n", asset.GetName())
	}

	return nil
}

// [END migrationcenter_v1_migrationcenter_assets_batchupdate]