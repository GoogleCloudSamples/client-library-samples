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

// [START networkconnectivity_v1beta_hubservice_spoke_update]

import (
	"context"
	"fmt"
	"io"

	networkconnectivity "cloud.google.com/go/networkconnectivity/apiv1beta"
	"cloud.google.com/go/networkconnectivity/apiv1beta/networkconnectivitypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateSpoke updates the description of a Network Connectivity Center spoke.
func updateSpoke(ctx context.Context, w io.Writer, projectID string, locationID string, spokeID string) error {
	client, err := networkconnectivity.NewHubClient(ctx)
	if err != nil {
		return fmt.Errorf("creating HubClient: %w", err)
	}
	defer client.Close()

	spoke := &networkconnectivitypb.Spoke{
		Name:        fmt.Sprintf("projects/%s/locations/%s/spokes/%s", projectID, locationID, spokeID),
		Description: "Updated spoke description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &networkconnectivitypb.UpdateSpokeRequest{
		Spoke:      spoke,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateSpoke(ctx, req)
	if err != nil {
		return fmt.Errorf("updating spoke %q in location %q, project %q: %w", spokeID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for spoke update %q in location %q, project %q: %w", spokeID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated spoke: %s\n", resp.GetName())
	return nil
}

// [END networkconnectivity_v1beta_hubservice_spoke_update]