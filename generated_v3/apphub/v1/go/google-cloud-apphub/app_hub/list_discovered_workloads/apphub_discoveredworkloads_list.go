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

// [START apphub_v1_apphub_discoveredworkloads_list]

import (
	"context"
	"fmt"
	"io"

	apphub "cloud.google.com/go/apphub/apiv1"
	apphubpb "cloud.google.com/go/apphub/apiv1/apphubpb"
	"google.golang.org/api/iterator"
)

// listDiscoveredWorkloads lists workloads discovered in the specified project and location.
func listDiscoveredWorkloads(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := apphub.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating apphub client: %w", err)
	}
	defer client.Close()

	req := &apphubpb.ListDiscoveredWorkloadsRequest{
		Parent: parent,
	}

	it := client.ListDiscoveredWorkloads(ctx, req)
	for {
		workload, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("iterating discovered workloads in location %q in project %q: %w", locationID, projectID, err)
		}
		fmt.Fprintf(w, "Discovered Workload: %s\n", workload.GetName())
	}

	return nil
}

// [END apphub_v1_apphub_discoveredworkloads_list]