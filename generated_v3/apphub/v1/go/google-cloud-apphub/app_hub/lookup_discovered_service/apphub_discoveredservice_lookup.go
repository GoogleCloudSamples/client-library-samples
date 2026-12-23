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

// [START apphub_v1_apphub_lookup_discovered_service]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/apphub/apiv1"
	"cloud.google.com/go/apphub/apiv1/apphubpb"
)

// lookupDiscoveredService looks up a registered service in App Hub by its resource URI.
func lookupDiscoveredService(ctx context.Context, w io.Writer, projectID string, locationID string, uri string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := apphub.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &apphubpb.LookupDiscoveredServiceRequest{
		Parent: parent,
		Uri:    uri,
	}

	resp, err := client.LookupDiscoveredService(ctx, req)
	if err != nil {
		return fmt.Errorf("looking up discovered service for URI %q in project %q, location %q: %w", uri, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Discovered service: %s\n", resp.GetDiscoveredService().GetName())
	return nil
}

// [END apphub_v1_apphub_lookup_discovered_service]