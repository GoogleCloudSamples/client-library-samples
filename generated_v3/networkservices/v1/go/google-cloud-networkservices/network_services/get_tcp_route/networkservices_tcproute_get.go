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

// [START networkservices_v1_networkservices_tcproute_get]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
)

// getTcpRoute retrieves a TCP route resource by its resource name.
func getTcpRoute(ctx context.Context, w io.Writer, projectID string, locationID string, tcpRouteID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/tcpRoutes/%s", projectID, locationID, tcpRouteID)

	client, err := networkservices.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.GetTcpRouteRequest{
		Name: name,
	}

	route, err := client.GetTcpRoute(ctx, req)
	if err != nil {
		return fmt.Errorf("GetTcpRoute failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved TCP route: %s\n", route.GetName())

	return nil
}

// [END networkservices_v1_networkservices_tcproute_get]