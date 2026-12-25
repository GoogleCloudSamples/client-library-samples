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

// [START networkservices_v1_networkservices_tlsroute_get]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	"cloud.google.com/go/networkservices/apiv1/networkservicespb"
)

// getTlsRoute retrieves an existing TLS route resource.
func getTlsRoute(ctx context.Context, w io.Writer, projectID string, locationID string, tlsRouteID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/tlsRoutes/%s", projectID, locationID, tlsRouteID)

	client, err := networkservices.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.GetTlsRouteRequest{
		Name: name,
	}

	route, err := client.GetTlsRoute(ctx, req)
	if err != nil {
		return fmt.Errorf("getting TLS route %q in location %q and project %q: %w", tlsRouteID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved TLS route: %s\n", route.GetName())
	return nil
}

// [END networkservices_v1_networkservices_tlsroute_get]