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

// [START file_v1_cloudfilestoremanager_restore_instance]

import (
	"context"
	"fmt"
	"io"

	filestore "cloud.google.com/go/filestore/apiv1"
	"cloud.google.com/go/filestore/apiv1/filestorepb"
)

// restoreInstance restores an existing Filestore instance from a backup.
func restoreInstance(ctx context.Context, w io.Writer, locationID string, instanceID string, backupLocationID string, backupID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID)
	fileShare := "vol1"
	sourceBackup := fmt.Sprintf("projects/%s/locations/%s/backups/%s", projectID, backupLocationID, backupID)

	client, err := filestore.NewCloudFilestoreManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudFilestoreManagerClient: %w", err)
	}
	defer client.Close()

	req := &filestorepb.RestoreInstanceRequest{
		Name:      name,
		FileShare: fileShare,
		Source: &filestorepb.RestoreInstanceRequest_SourceBackup{
			SourceBackup: sourceBackup,
		},
	}

	op, err := client.RestoreInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("restoring instance %q in location %q in project %q: %w", instanceID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for instance %q restore in location %q in project %q: %w", instanceID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Restored Filestore instance: %s\n", resp.GetName())
	return nil
}

// [END file_v1_cloudfilestoremanager_restore_instance]