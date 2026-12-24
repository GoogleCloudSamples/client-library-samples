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

// [START bigquerymigration_v2_migrationservice_migrationworkflows_list]

import (
	"context"
	"fmt"
	"io"

	bigquerymigration "cloud.google.com/go/bigquery/migration/apiv2"
	"cloud.google.com/go/bigquery/migration/apiv2/migrationpb"
	"google.golang.org/api/iterator"
)

// Use the ListMigrationWorkflows method.
func listMigrationWorkflows(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := bigquerymigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &migrationpb.ListMigrationWorkflowsRequest{
		Parent: parent,
	}

	it := client.ListMigrationWorkflows(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate migration workflows: %w", err)
		}
		fmt.Fprintf(w, "Workflow: %s (State: %s)\n", resp.GetName(), resp.GetState())
	}

	return nil
}

// [END bigquerymigration_v2_migrationservice_migrationworkflows_list]