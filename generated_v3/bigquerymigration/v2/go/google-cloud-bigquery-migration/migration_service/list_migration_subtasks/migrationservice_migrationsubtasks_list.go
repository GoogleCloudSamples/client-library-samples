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

// [START bigquerymigration_v2_migrationservice_migrationsubtasks_list]

import (
	"context"
	"fmt"
	"io"

	bigquerymigration "cloud.google.com/go/bigquery/migration/apiv2"
	migrationpb "cloud.google.com/go/bigquery/migration/apiv2/migrationpb"
	"google.golang.org/api/iterator"
)

// listMigrationSubtasks lists the subtasks within a migration workflow.
func listMigrationSubtasks(ctx context.Context, w io.Writer, projectID string, locationID string, workflowID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/workflows/%s", projectID, locationID, workflowID)

	client, err := bigquerymigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &migrationpb.ListMigrationSubtasksRequest{
		Parent: parent,
	}

	it := client.ListMigrationSubtasks(ctx, req)
	for {
		subtask, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to list subtasks: %w", err)
		}
		fmt.Fprintf(w, "Found subtask: %s (State: %s)\n", subtask.GetName(), subtask.GetState())
	}

	return nil
}

// [END bigquerymigration_v2_migrationservice_migrationsubtasks_list]