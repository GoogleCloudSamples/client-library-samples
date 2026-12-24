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

// [START datamigration_v1_datamigrationservice_seed_conversion_workspace]

import (
	"context"
	"fmt"
	"io"
	"strings"

	datamigration "cloud.google.com/go/clouddms/apiv1"
	"cloud.google.com/go/clouddms/apiv1/clouddmspb"
)

// seedConversionWorkspace populates a conversion workspace with the schema structure.
func seedConversionWorkspace(ctx context.Context, w io.Writer, projectID string, locationID string, conversionWorkspaceID string, sourceConnectionProfile string) error {
	client, err := datamigration.NewDataMigrationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataMigrationClient failed: %w", err)
	}
	defer client.Close()

	req := &clouddmspb.SeedConversionWorkspaceRequest{
		Name: fmt.Sprintf("projects/%s/locations/%s/conversionWorkspaces/%s", projectID, locationID, conversionWorkspaceID),
	}
	if sourceConnectionProfile != "" {
		if !strings.HasPrefix(sourceConnectionProfile, "projects/") {
			sourceConnectionProfile = fmt.Sprintf("projects/%s/locations/%s/connectionProfiles/%s", projectID, locationID, sourceConnectionProfile)
		}
		req.SeedFrom = &clouddmspb.SeedConversionWorkspaceRequest_SourceConnectionProfile{
			SourceConnectionProfile: sourceConnectionProfile,
		}
	}

	op, err := client.SeedConversionWorkspace(ctx, req)
	if err != nil {
		return fmt.Errorf("SeedConversionWorkspace: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Seeded conversion workspace: %s\n", resp.GetName())
	return nil
}

// [END datamigration_v1_datamigrationservice_seed_conversion_workspace]