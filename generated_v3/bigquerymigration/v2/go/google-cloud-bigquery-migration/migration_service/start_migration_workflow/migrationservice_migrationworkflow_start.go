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

// [START bigquerymigration_v2_migrationservice_start_migration_workflow]

import (
	"context"
	"fmt"
	"io"

	bigquerymigration "cloud.google.com/go/bigquery/migration/apiv2"
	migrationpb "cloud.google.com/go/bigquery/migration/apiv2/migrationpb"
)

// startMigrationWorkflow starts a migration workflow that is in DRAFT state.
func startMigrationWorkflow(ctx context.Context, w io.Writer, projectID string, locationID string, workflowID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/workflows/%s", projectID, locationID, workflowID)

	client, err := bigquerymigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	req := &migrationpb.StartMigrationWorkflowRequest{
		Name: name,
	}

	if err := client.StartMigrationWorkflow(ctx, req); err != nil {
		return fmt.Errorf("StartMigrationWorkflow: %w", err)
	}

	fmt.Fprintf(w, "Started migration workflow: %s\n", name)
	return nil
}

// [END bigquerymigration_v2_migrationservice_start_migration_workflow]