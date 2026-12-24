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

// [START netapp_v1_netapp_snapshot_create]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
)

// createSnapshot creates a new NetApp snapshot for the specified volume.
func createSnapshot(ctx context.Context, w io.Writer, projectID string, locationID string, volumeID string, snapshotID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/volumes/%s", projectID, locationID, volumeID)
	snapshot := &netapppb.Snapshot{
		Description: "Snapshot created via API",
	}

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.CreateSnapshotRequest{
		Parent:     parent,
		SnapshotId: snapshotID,
		Snapshot:   snapshot,
	}

	op, err := client.CreateSnapshot(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateSnapshot failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created snapshot: %s\n", resp.GetName())
	return nil
}

// [END netapp_v1_netapp_snapshot_create]