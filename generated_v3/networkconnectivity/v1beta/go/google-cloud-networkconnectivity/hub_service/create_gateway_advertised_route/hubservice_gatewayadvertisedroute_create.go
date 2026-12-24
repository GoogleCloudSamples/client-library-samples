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

// [START networkconnectivity_v1beta_hubservice_gatewayadvertisedroute_create]

import (
	"context"
	"fmt"
	"io"

	networkconnectivity "cloud.google.com/go/networkconnectivity/apiv1beta"
	networkconnectivitypb "cloud.google.com/go/networkconnectivity/apiv1beta/networkconnectivitypb"
)

// createGatewayAdvertisedRoute creates a gateway advertised route in the specified spoke.
func createGatewayAdvertisedRoute(ctx context.Context, w io.Writer, gatewayAdvertisedRouteID string, projectID string, locationID string, spokeID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/spokes/%s", projectID, locationID, spokeID)
	gatewayAdvertisedRoute := &networkconnectivitypb.GatewayAdvertisedRoute{
		IpRange:   "10.0.0.0/24",
		Recipient: networkconnectivitypb.GatewayAdvertisedRoute_ADVERTISE_TO_HUB,
	}

	client, err := networkconnectivity.NewHubClient(ctx)
	if err != nil {
		return fmt.Errorf("NewHubClient failed: %w", err)
	}
	defer client.Close()

	req := &networkconnectivitypb.CreateGatewayAdvertisedRouteRequest{
		Parent:                   parent,
		GatewayAdvertisedRouteId: gatewayAdvertisedRouteID,
		GatewayAdvertisedRoute:   gatewayAdvertisedRoute,
	}

	op, err := client.CreateGatewayAdvertisedRoute(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateGatewayAdvertisedRoute failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for operation failed: %w", err)
	}

	fmt.Fprintf(w, "Created gateway advertised route: %s\n", resp.GetName())
	return nil
}

// [END networkconnectivity_v1beta_hubservice_gatewayadvertisedroute_create]