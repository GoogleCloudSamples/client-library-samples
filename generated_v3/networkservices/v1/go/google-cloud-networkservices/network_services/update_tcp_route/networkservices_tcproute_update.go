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

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
	fieldmaskpb "google.golang.org/protobuf/types/known/fieldmaskpb"
)

// [START networkservices_v1_networkservices_tcproute_update]

// updateTcpRoute updates the description of an existing TCP route.
func updateTcpRoute(ctx context.Context, w io.Writer, projectID string, locationID string, tcpRouteID string) error {
	client, err := networkservices.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating networkservices client: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/tcpRoutes/%s", projectID, locationID, tcpRouteID)

	// Fetch the existing route so required fields like rules are retained during update validation.
	tcpRoute, err := client.GetTcpRoute(ctx, &networkservicespb.GetTcpRouteRequest{
		Name: name,
	})
	if err != nil {
		return fmt.Errorf("getting TCP route %q in location %q in project %q: %w", tcpRouteID, locationID, projectID, err)
	}
	tcpRoute.Description = "Updated description for TCP route"

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &networkservicespb.UpdateTcpRouteRequest{
		UpdateMask: updateMask,
		TcpRoute:   tcpRoute,
	}

	op, err := client.UpdateTcpRoute(ctx, req)
	if err != nil {
		return fmt.Errorf("updating TCP route %q in location %q in project %q: %w", tcpRouteID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for TCP route %q update in location %q in project %q: %w", tcpRouteID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated TCP route: %s\n", resp.GetName())
	return nil
}

// [END networkservices_v1_networkservices_tcproute_update]