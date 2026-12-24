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

// [START networkservices_v1_networkservices_tcproute_create]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
)

// Use the CreateTcpRoute method.
func createTcpRoute(ctx context.Context, w io.Writer, projectID string, locationID string, tcpRouteID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	rule := &networkservicespb.TcpRoute_RouteRule{
		Matches: []*networkservicespb.TcpRoute_RouteMatch{
			{
				Address: "0.0.0.0/0",
				Port:    "8080",
			},
		},
		Action: &networkservicespb.TcpRoute_RouteAction{
			OriginalDestination: true,
		},
	}

	tcpRoute := &networkservicespb.TcpRoute{
		Rules: []*networkservicespb.TcpRoute_RouteRule{rule},
	}

	client, err := networkservices.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating networkservices client: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.CreateTcpRouteRequest{
		Parent:     parent,
		TcpRouteId: tcpRouteID,
		TcpRoute:   tcpRoute,
	}

	op, err := client.CreateTcpRoute(ctx, req)
	if err != nil {
		return fmt.Errorf("creating TCP route %q in location %q in project %q: %w", tcpRouteID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for TCP route %q creation in location %q in project %q: %w", tcpRouteID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created TCP route: %s\n", resp.GetName())
	return nil
}

// [END networkservices_v1_networkservices_tcproute_create]