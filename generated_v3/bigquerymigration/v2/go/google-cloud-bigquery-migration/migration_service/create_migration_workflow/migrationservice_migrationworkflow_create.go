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

// [START bigquerymigration_v2_migrationservice_migrationworkflow_create]

import (
	"context"
	"fmt"
	"io"

	bigquerymigration "cloud.google.com/go/bigquery/migration/apiv2"
	"cloud.google.com/go/bigquery/migration/apiv2/migrationpb"
)

// createMigrationWorkflow creates a BigQuery migration workflow.
func createMigrationWorkflow(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	migrationWorkflow := &migrationpb.MigrationWorkflow{
		DisplayName: "example-migration-workflow",
		Tasks: map[string]*migrationpb.MigrationTask{
			"example-translation-task": {
				Type: "Translation_Teradata2BQ",
				TaskDetails: &migrationpb.MigrationTask_TranslationConfigDetails{
					TranslationConfigDetails: &migrationpb.TranslationConfigDetails{
						SourceLocation: &migrationpb.TranslationConfigDetails_GcsSourcePath{
							GcsSourcePath: "gs://example-bucket/input/",
						},
						TargetLocation: &migrationpb.TranslationConfigDetails_GcsTargetPath{
							GcsTargetPath: "gs://example-bucket/output/",
						},
						SourceDialect: &migrationpb.Dialect{
							DialectValue: &migrationpb.Dialect_TeradataDialect{
								TeradataDialect: &migrationpb.TeradataDialect{},
							},
						},
						TargetDialect: &migrationpb.Dialect{
							DialectValue: &migrationpb.Dialect_BigqueryDialect{
								BigqueryDialect: &migrationpb.BigQueryDialect{},
							},
						},
					},
				},
			},
		},
	}

	client, err := bigquerymigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("bigquerymigration.NewClient: %w", err)
	}
	defer client.Close()

	req := &migrationpb.CreateMigrationWorkflowRequest{
		Parent:            parent,
		MigrationWorkflow: migrationWorkflow,
	}

	resp, err := client.CreateMigrationWorkflow(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateMigrationWorkflow (project=%s, location=%s): %w", projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created migration workflow: %s\n", resp.GetName())
	fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
	fmt.Fprintf(w, "Create Time: %v\n", resp.GetCreateTime().AsTime())
	fmt.Fprintf(w, "State: %s\n", resp.GetState())
	return nil
}

// [END bigquerymigration_v2_migrationservice_migrationworkflow_create]