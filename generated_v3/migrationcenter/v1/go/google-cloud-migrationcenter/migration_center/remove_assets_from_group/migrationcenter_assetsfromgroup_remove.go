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

// [START migrationcenter_v1_migrationcenter_remove_assets_from_group]

import (
	"context"
	"fmt"
	"io"
	"strings"

	migrationcenter "cloud.google.com/go/migrationcenter/apiv1"
	migrationcenterpb "cloud.google.com/go/migrationcenter/apiv1/migrationcenterpb"
)

// removeAssetsFromGroup removes an asset from a Migration Center group.
func removeAssetsFromGroup(ctx context.Context, w io.Writer, projectID string, locationID string, groupID string, assetID string) error {
	group := fmt.Sprintf("projects/%s/locations/%s/groups/%s", projectID, locationID, groupID)
	if !strings.HasPrefix(assetID, "projects/") {
		assetID = fmt.Sprintf("projects/%s/locations/%s/assets/%s", projectID, locationID, assetID)
	}
	assets := &migrationcenterpb.AssetList{
		AssetIds: []string{assetID},
	}

	client, err := migrationcenter.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("migrationcenter.NewClient: %w", err)
	}
	defer client.Close()

	req := &migrationcenterpb.RemoveAssetsFromGroupRequest{
		Group:  group,
		Assets: assets,
	}

	op, err := client.RemoveAssetsFromGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("client.RemoveAssetsFromGroup: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("op.Wait: %w", err)
	}

	fmt.Fprintf(w, "Removed assets from group: %s\n", resp.GetName())
	return nil
}

// [END migrationcenter_v1_migrationcenter_remove_assets_from_group]