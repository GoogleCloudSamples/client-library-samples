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

// [START networkservices_v1_networkservices_gatewayrouteview_get]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
)

// getGatewayRouteView retrieves a specific route view associated with a Gateway.
func getGatewayRouteView(ctx context.Context, w io.Writer, projectID string, locationID string, gatewayID string, routeViewID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/gateways/%s/routeViews/%s", projectID, locationID, gatewayID, routeViewID)

	client, err := networkservices.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.GetGatewayRouteViewRequest{
		Name: name,
	}

	routeView, err := client.GetGatewayRouteView(ctx, req)
	if err != nil {
		return fmt.Errorf("getting gateway route view %q for gateway %q in project %q and location %q: %w", routeViewID, gatewayID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved gateway route view: %s\n", routeView.GetName())

	return nil
}

// [END networkservices_v1_networkservices_gatewayrouteview_get]