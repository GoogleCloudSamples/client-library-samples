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

// [START networkservices_v1_depservice_lbrouteextensions_list]

import (
	"context"
	"fmt"
	"io"

	networkservices "cloud.google.com/go/networkservices/apiv1"
	networkservicespb "cloud.google.com/go/networkservices/apiv1/networkservicespb"
	"google.golang.org/api/iterator"
)

// listLbRouteExtensions lists the route extensions in the specified location.
func listLbRouteExtensions(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := networkservices.NewDepClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DepClient: %w", err)
	}
	defer client.Close()

	req := &networkservicespb.ListLbRouteExtensionsRequest{
		Parent: parent,
	}

	it := client.ListLbRouteExtensions(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing lb route extensions in location %q in project %q: %w", locationID, projectID, err)
		}
		fmt.Fprintf(w, "Route extension: %s\n", resp.GetName())
	}

	return nil
}

// [END networkservices_v1_depservice_lbrouteextensions_list]