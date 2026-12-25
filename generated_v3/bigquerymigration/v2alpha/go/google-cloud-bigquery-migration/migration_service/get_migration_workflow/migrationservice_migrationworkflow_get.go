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

// [START bigquerymigration_v2alpha_migrationservice_migrationworkflow_get]

import (
	"context"
	"fmt"
	"io"

	migration "cloud.google.com/go/bigquery/migration/apiv2alpha"
	migrationpb "cloud.google.com/go/bigquery/migration/apiv2alpha/migrationpb"
)

// getMigrationWorkflow retrieves the details of an existing BigQuery migration workflow.
func getMigrationWorkflow(ctx context.Context, w io.Writer, projectID string, locationID string, workflowID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/workflows/%s", projectID, locationID, workflowID)

	client, err := migration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating migration client: %w", err)
	}
	defer client.Close()

	req := &migrationpb.GetMigrationWorkflowRequest{
		Name: name,
	}

	workflow, err := client.GetMigrationWorkflow(ctx, req)
	if err != nil {
		return fmt.Errorf("getting migration workflow %q in project %q, location %q: %w", workflowID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved migration workflow: %s\n", workflow.GetName())
	fmt.Fprintf(w, "State: %s\n", workflow.GetState())

	return nil
}

// [END bigquerymigration_v2alpha_migrationservice_migrationworkflow_get]