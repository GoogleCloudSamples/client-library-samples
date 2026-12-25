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

// [START file_v1_cloudfilestoremanager_snapshot_update]

import (
	"context"
	"fmt"
	"io"

	file "cloud.google.com/go/filestore/apiv1"
	filestorepb "cloud.google.com/go/filestore/apiv1/filestorepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateSnapshot updates the description of a Filestore snapshot.
func updateSnapshot(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string, snapshotID string) error {
	snapshot := &filestorepb.Snapshot{
		Name:        fmt.Sprintf("projects/%s/locations/%s/instances/%s/snapshots/%s", projectID, locationID, instanceID, snapshotID),
		Description: "Updated snapshot description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := file.NewCloudFilestoreManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCloudFilestoreManagerClient failed: %w", err)
	}
	defer client.Close()

	req := &filestorepb.UpdateSnapshotRequest{
		Snapshot:   snapshot,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateSnapshot(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateSnapshot failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated snapshot: %s\n", resp.GetName())
	return nil
}

// [END file_v1_cloudfilestoremanager_snapshot_update]