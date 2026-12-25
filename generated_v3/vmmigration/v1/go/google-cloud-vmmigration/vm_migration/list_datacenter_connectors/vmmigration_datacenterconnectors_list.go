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

// [START vmmigration_v1_vmmigration_datacenterconnectors_list]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/vmmigration/apiv1"
	vmmigrationpb "cloud.google.com/go/vmmigration/apiv1/vmmigrationpb"
	"google.golang.org/api/iterator"
)

// listDatacenterConnectors lists the datacenter connectors for a source in Migrate to Virtual Machines.
func listDatacenterConnectors(ctx context.Context, w io.Writer, projectID string, locationID string, sourceID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/sources/%s", projectID, locationID, sourceID)

	client, err := vmmigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating vmmigration client for source %q in location %q, project %q: %w", sourceID, locationID, projectID, err)
	}
	defer client.Close()

	req := &vmmigrationpb.ListDatacenterConnectorsRequest{
		Parent: parent,
	}

	it := client.ListDatacenterConnectors(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing datacenter connectors for source %q in location %q, project %q: %w", sourceID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Datacenter connector: %s\n", resp.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintln(w, "No datacenter connectors found.")
	}

	return nil
}

// [END vmmigration_v1_vmmigration_datacenterconnectors_list]