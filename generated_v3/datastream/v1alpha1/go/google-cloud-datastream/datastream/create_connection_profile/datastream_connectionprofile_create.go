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

// [START datastream_v1alpha1_datastream_connectionprofile_create]

import (
	"context"
	"fmt"
	"io"

	datastream "cloud.google.com/go/datastream/apiv1alpha1"
	datastreampb "cloud.google.com/go/datastream/apiv1alpha1/datastreampb"
)

// createConnectionProfile creates a Cloud Storage connection profile in Datastream.
func createConnectionProfile(ctx context.Context, w io.Writer, connectionProfileID string, projectID string, locationID string, bucketID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	connectionProfile := &datastreampb.ConnectionProfile{
		DisplayName: "example-connection-profile",
		Profile: &datastreampb.ConnectionProfile_GcsProfile{
			GcsProfile: &datastreampb.GcsProfile{
				BucketName: bucketID,
				RootPath:   "/",
			},
		},
		Connectivity: &datastreampb.ConnectionProfile_NoConnectivity{
			NoConnectivity: &datastreampb.NoConnectivitySettings{},
		},
	}

	client, err := datastream.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating datastream client: %w", err)
	}
	defer client.Close()

	req := &datastreampb.CreateConnectionProfileRequest{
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

// [END datastream_v1alpha1_datastream_connectionprofile_create]