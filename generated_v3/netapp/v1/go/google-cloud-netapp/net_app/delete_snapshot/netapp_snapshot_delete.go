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

// [START netapp_v1_netapp_snapshot_delete]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
)

// deleteSnapshot deletes an existing NetApp snapshot.
func deleteSnapshot(ctx context.Context, w io.Writer, projectID string, locationID string, volumeID string, snapshotID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/volumes/%s/snapshots/%s", projectID, locationID, volumeID, snapshotID)

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.DeleteSnapshotRequest{
		Name: name,
	}

	op, err := client.DeleteSnapshot(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteSnapshot failed: %w", err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted snapshot: %s\n", name)

	return nil
}

// [END netapp_v1_netapp_snapshot_delete]