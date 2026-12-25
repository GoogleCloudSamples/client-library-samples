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

// [START datamigration_v1_datamigrationservice_connectionprofile_create]

import (
	"context"
	"fmt"
	"io"

	clouddms "cloud.google.com/go/clouddms/apiv1"
	clouddmspb "cloud.google.com/go/clouddms/apiv1/clouddmspb"
)

// Use the CreateConnectionProfile method.
func createConnectionProfile(ctx context.Context, w io.Writer, connectionProfileID string, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	connectionProfile := &clouddmspb.ConnectionProfile{
		DisplayName: "Sample Connection Profile",
		ConnectionProfile: &clouddmspb.ConnectionProfile_Mysql{
			Mysql: &clouddmspb.MySqlConnectionProfile{
				Host:     "10.0.0.1",
				Port:     3306,
				Username: "dbuser",
				Password: "dbpassword",
			},
		},
	}

	client, err := clouddms.NewDataMigrationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataMigrationClient: %w", err)
	}
	defer client.Close()

	req := &clouddmspb.CreateConnectionProfileRequest{
		Parent:              parent,
		ConnectionProfileId: connectionProfileID,
		ConnectionProfile:   connectionProfile,
	}

	op, err := client.CreateConnectionProfile(ctx, req)
	if err != nil {
		return fmt.Errorf("creating connection profile %q in project %q, location %q: %w", connectionProfileID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for connection profile %q creation in project %q, location %q: %w", connectionProfileID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created connection profile: %s\n", resp.GetName())
	return nil
}

// [END datamigration_v1_datamigrationservice_connectionprofile_create]