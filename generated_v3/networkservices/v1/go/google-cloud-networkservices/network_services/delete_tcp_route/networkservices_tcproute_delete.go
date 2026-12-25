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

// [START networkservices_v1_networkservices_tcproute_delete]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
)

// deleteTcpRoute deletes an existing TCP route.
func deleteTcpRoute(ctx context.Context, w io.Writer, projectID string, locationID string, tcpRouteID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/tcpRoutes/%s", projectID, locationID, tcpRouteID)

	client, err := networkservices.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.DeleteTcpRouteRequest{
		Name: name,
	}

	op, err := client.DeleteTcpRoute(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting TCP route %q in location %q for project %q: %w", tcpRouteID, locationID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for deletion of TCP route %q in location %q for project %q: %w", tcpRouteID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted TCP route: %s\n", name)
	return nil
}

// [END networkservices_v1_networkservices_tcproute_delete]