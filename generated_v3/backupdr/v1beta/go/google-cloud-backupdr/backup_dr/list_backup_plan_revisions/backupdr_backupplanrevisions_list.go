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

// [START backupdr_v1beta_backupdr_backupplanrevisions_list]

import (
	"context"
	"fmt"
	"io"

	backupdr "cloud.google.com/go/backupdr/apiv1beta"
	"cloud.google.com/go/backupdr/apiv1beta/backupdrpb"
	"google.golang.org/api/iterator"
)

// listBackupPlanRevisions lists revisions for a backup plan in a given project and location.
func listBackupPlanRevisions(ctx context.Context, w io.Writer, projectID string, locationID string, backupPlanID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/backupPlans/%s", projectID, locationID, backupPlanID)

	client, err := backupdr.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client in project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &backupdrpb.ListBackupPlanRevisionsRequest{
		Parent: parent,
	}

	it := client.ListBackupPlanRevisions(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing backup plan revisions for backup plan %q in location %q, project %q: %w", backupPlanID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Backup plan revision: %s\n", resp.GetName())
	}

	return nil
}

// [END backupdr_v1beta_backupdr_backupplanrevisions_list]