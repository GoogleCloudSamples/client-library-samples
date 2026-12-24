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

// [START datastream_v1alpha1_datastream_connectionprofile_delete]

import (
	"context"
	"fmt"
	"io"

	datastream "cloud.google.com/go/datastream/apiv1alpha1"
	"cloud.google.com/go/datastream/apiv1alpha1/datastreampb"
)

// deleteConnectionProfile deletes an existing Datastream connection profile.
func deleteConnectionProfile(ctx context.Context, w io.Writer, projectID string, locationID string, connectionProfileID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/connectionProfiles/%s", projectID, locationID, connectionProfileID)

	client, err := datastream.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating datastream client: %w", err)
	}
	defer client.Close()

	req := &datastreampb.DeleteConnectionProfileRequest{
		Name: name,
	}

	op, err := client.DeleteConnectionProfile(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting connection profile %q in location %q in project %q: %w", connectionProfileID, locationID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for deletion of connection profile %q in location %q in project %q: %w", connectionProfileID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted connection profile: %s\n", name)
	return nil
}

// [END datastream_v1alpha1_datastream_connectionprofile_delete]