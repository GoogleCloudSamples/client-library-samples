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

// [START datamigration_v1_datamigrationservice_migrationjob_get]

import (
	"context"
	"fmt"
	"io"

	datamigration "cloud.google.com/go/clouddms/apiv1"
	clouddmspb "cloud.google.com/go/clouddms/apiv1/clouddmspb"
)

// getMigrationJob retrieves details of a specific migration job.
func getMigrationJob(ctx context.Context, w io.Writer, projectID string, locationID string, migrationJobID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/migrationJobs/%s", projectID, locationID, migrationJobID)

	client, err := datamigration.NewDataMigrationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataMigrationClient failed: %w", err)
	}
	defer client.Close()

	req := &clouddmspb.GetMigrationJobRequest{
		Name: name,
	}

	resp, err := client.GetMigrationJob(ctx, req)
	if err != nil {
		return fmt.Errorf("GetMigrationJob failed: %w", err)
	}

	fmt.Fprintf(w, "Migration job name: %s\n", resp.GetName())
	fmt.Fprintf(w, "State: %s\n", resp.GetState())
	fmt.Fprintf(w, "Type: %s\n", resp.GetType())

	return nil
}

// [END datamigration_v1_datamigrationservice_migrationjob_get]