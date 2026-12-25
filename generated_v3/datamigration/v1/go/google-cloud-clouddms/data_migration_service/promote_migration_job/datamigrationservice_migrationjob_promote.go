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

// [START datamigration_v1_datamigrationservice_promote_migration_job]

import (
	"context"
	"fmt"
	"io"

	datamigration "cloud.google.com/go/clouddms/apiv1"
	clouddmspb "cloud.google.com/go/clouddms/apiv1/clouddmspb"
)

// promoteMigrationJob promotes an existing continuous migration job to complete data replication.
func promoteMigrationJob(ctx context.Context, w io.Writer, projectID string, locationID string, migrationJobID string) error {
	client, err := datamigration.NewDataMigrationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataMigrationClient failed: %w", err)
	}
	defer client.Close()

	req := &clouddmspb.PromoteMigrationJobRequest{
		Name: fmt.Sprintf("projects/%s/locations/%s/migrationJobs/%s", projectID, locationID, migrationJobID),
	}

	op, err := client.PromoteMigrationJob(ctx, req)
	if err != nil {
		return fmt.Errorf("PromoteMigrationJob failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for PromoteMigrationJob operation failed: %w", err)
	}

	fmt.Fprintf(w, "Promoted migration job: %s (state: %s)\n", resp.GetName(), resp.GetState())
	return nil
}

// [END datamigration_v1_datamigrationservice_promote_migration_job]