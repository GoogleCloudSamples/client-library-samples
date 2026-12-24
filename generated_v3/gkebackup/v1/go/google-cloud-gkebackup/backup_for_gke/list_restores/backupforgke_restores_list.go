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

// [START gkebackup_v1_backupforgke_restores_list]

import (
	"context"
	"fmt"
	"io"

	gkebackup "cloud.google.com/go/gkebackup/apiv1"
	gkebackuppb "cloud.google.com/go/gkebackup/apiv1/gkebackuppb"
	"google.golang.org/api/iterator"
)

// listRestores retrieves and lists all restores for a specified restore plan.
func listRestores(ctx context.Context, w io.Writer, projectID string, locationID string, restorePlanID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/restorePlans/%s", projectID, locationID, restorePlanID)

	client, err := gkebackup.NewBackupForGKEClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBackupForGKEClient failed: %w", err)
	}
	defer client.Close()

	req := &gkebackuppb.ListRestoresRequest{
		Parent: parent,
	}

	it := client.ListRestores(ctx, req)
	for {
		restore, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate restores: %w", err)
		}

		fmt.Fprintf(w, "Restore: %s (State: %s)\n", restore.GetName(), restore.GetState())
	}

	return nil
}

// [END gkebackup_v1_backupforgke_restores_list]