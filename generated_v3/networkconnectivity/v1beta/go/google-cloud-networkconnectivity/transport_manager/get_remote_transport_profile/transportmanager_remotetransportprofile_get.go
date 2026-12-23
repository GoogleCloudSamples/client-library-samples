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

// [START networkconnectivity_v1beta_transportmanager_remotetransportprofile_get]

import (
	"context"
	"fmt"
	"io"

	networkconnectivity "cloud.google.com/go/networkconnectivity/apiv1beta"
	networkconnectivitypb "cloud.google.com/go/networkconnectivity/apiv1beta/networkconnectivitypb"
)

// getRemoteTransportProfile retrieves the details of a specific remote transport profile.
func getRemoteTransportProfile(ctx context.Context, w io.Writer, projectID string, locationID string, remoteTransportProfileID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/remoteTransportProfiles/%s", projectID, locationID, remoteTransportProfileID)

	client, err := networkconnectivity.NewTransportManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("creating TransportManagerClient: %w", err)
	}
	defer client.Close()

	req := &networkconnectivitypb.GetRemoteTransportProfileRequest{
		Name: name,
	}

	response, err := client.GetRemoteTransportProfile(ctx, req)
	if err != nil {
		return fmt.Errorf("getting remote transport profile %q in location %q in project %q: %w", remoteTransportProfileID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved remote transport profile: %s\n", response.GetName())

	return nil
}

// [END networkconnectivity_v1beta_transportmanager_remotetransportprofile_get]