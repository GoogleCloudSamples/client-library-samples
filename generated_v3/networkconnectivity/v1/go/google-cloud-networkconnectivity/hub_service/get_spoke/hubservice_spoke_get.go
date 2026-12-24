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

// [START networkconnectivity_v1_hubservice_spoke_get]

import (
	"context"
	"fmt"
	"io"
	"time"

	networkconnectivity "cloud.google.com/go/networkconnectivity/apiv1"
	networkconnectivitypb "cloud.google.com/go/networkconnectivity/apiv1/networkconnectivitypb"
)

// getSpoke retrieves details about a Network Connectivity Center spoke.
func getSpoke(ctx context.Context, w io.Writer, projectID string, locationID string, spokeID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/spokes/%s", projectID, locationID, spokeID)

	client, err := networkconnectivity.NewHubClient(ctx)
	if err != nil {
		return fmt.Errorf("NewHubClient failed: %w", err)
	}
	defer client.Close()

	req := &networkconnectivitypb.GetSpokeRequest{
		Name: name,
	}

	response, err := client.GetSpoke(ctx, req)
	if err != nil {
		return fmt.Errorf("GetSpoke: %w", err)
	}

	fmt.Fprintf(w, "Spoke Name: %s\n", response.GetName())
	if response.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", response.GetCreateTime().AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Hub: %s\n", response.GetHub())
	fmt.Fprintf(w, "State: %s\n", response.GetState())
	return nil
}

// [END networkconnectivity_v1_hubservice_spoke_get]
