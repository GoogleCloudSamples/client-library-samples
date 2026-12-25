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

// [START datamigration_v1_datamigrationservice_connectionprofile_update]

import (
	"context"
	"fmt"
	"io"

	clouddms "cloud.google.com/go/clouddms/apiv1"
	"cloud.google.com/go/clouddms/apiv1/clouddmspb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateConnectionProfile updates the display name of an existing connection profile.
func updateConnectionProfile(ctx context.Context, w io.Writer, projectID string, locationID string, connectionProfileID string) error {
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}
	connectionProfile := &clouddmspb.ConnectionProfile{
		Name:        fmt.Sprintf("projects/%s/locations/%s/connectionProfiles/%s", projectID, locationID, connectionProfileID),
		DisplayName: "Updated Connection Profile",
	}

	client, err := clouddms.NewDataMigrationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataMigrationClient: %w", err)
	}
	defer client.Close()

	req := &clouddmspb.UpdateConnectionProfileRequest{
		UpdateMask:        updateMask,
		ConnectionProfile: connectionProfile,
	}

	op, err := client.UpdateConnectionProfile(ctx, req)
	if err != nil {
		return fmt.Errorf("updating connection profile %q in project %q location %q: %w", connectionProfileID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for connection profile %q update in project %q location %q: %w", connectionProfileID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated connection profile: %s\n", resp.GetName())
	return nil
}

// [END datamigration_v1_datamigrationservice_connectionprofile_update]