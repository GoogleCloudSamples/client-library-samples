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

// [START memorystore_v1beta_memorystore_backup_delete]

import (
	"context"
	"fmt"
	"io"

	memorystore "cloud.google.com/go/memorystore/apiv1beta"
	memorystorepb "cloud.google.com/go/memorystore/apiv1beta/memorystorepb"
)

// Use the DeleteBackup method.
func deleteBackup(ctx context.Context, w io.Writer, projectID string, locationID string, backupCollectionID string, backupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/backupCollections/%s/backups/%s", projectID, locationID, backupCollectionID, backupID)

	client, err := memorystore.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating memorystore client: %w", err)
	}
	defer client.Close()

	req := &memorystorepb.DeleteBackupRequest{
		Name: name,
	}

	op, err := client.DeleteBackup(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting backup %q in backup collection %q, location %q, project %q: %w", backupID, backupCollectionID, locationID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for backup %q deletion in backup collection %q, location %q, project %q: %w", backupID, backupCollectionID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted backup: %s\n", name)
	return nil
}

// [END memorystore_v1beta_memorystore_backup_delete]