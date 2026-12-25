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

// [START edgenetwork_v1_edgenetwork_routers_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	edgenetwork "cloud.google.com/go/edgenetwork/apiv1"
	edgenetworkpb "cloud.google.com/go/edgenetwork/apiv1/edgenetworkpb"
	"google.golang.org/api/iterator"
)

// listRouters lists all routers in the specified zone.
func listRouters(ctx context.Context, w io.Writer, projectID string, locationID string, zoneID string) error {
	// Fall back to wildcard "-" when no zone is specified to query across all zones in the location.
	if zoneID == "" {
		zoneID = "-"
	}
	parent := fmt.Sprintf("projects/%s/locations/%s/zones/%s", projectID, locationID, zoneID)

	client, err := edgenetwork.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client for project %q in location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &edgenetworkpb.ListRoutersRequest{
		Parent: parent,
	}

	it := client.ListRouters(ctx, req)
	var count int
	for {
		router, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing routers in zone %q in location %q of project %q: %w", zoneID, locationID, projectID, err)
		}
		count++
		fmt.Fprintf(w, "Router: %s\n", router.GetName())
	}

	if count == 0 {
		fmt.Fprintln(w, "No routers found.")
	}

	return nil
}

// [END edgenetwork_v1_edgenetwork_routers_list]