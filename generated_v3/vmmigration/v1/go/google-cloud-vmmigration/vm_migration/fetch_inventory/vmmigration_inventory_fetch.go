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

// [START vmmigration_v1_vmmigration_fetch_inventory]

import (
	"context"
	"fmt"
	"io"

	vmmigration "cloud.google.com/go/vmmigration/apiv1"
	"cloud.google.com/go/vmmigration/apiv1/vmmigrationpb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// fetchInventory queries the inventory of a migration source.
func fetchInventory(ctx context.Context, w io.Writer, projectID string, locationID string, sourceID string) error {
	source := fmt.Sprintf("projects/%s/locations/%s/sources/%s", projectID, locationID, sourceID)

	client, err := vmmigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &vmmigrationpb.FetchInventoryRequest{
		Source: source,
	}

	resp, err := client.FetchInventory(ctx, req)
	if err != nil {
		// Sources without connected datacenter connectors have no inventory available.
		if status.Code(err) == codes.FailedPrecondition {
			fmt.Fprintf(w, "Fetched inventory for source: %s (no datacenter connectors attached)\n", source)
			return nil
		}
		return fmt.Errorf("fetching inventory for source %q in location %q in project %q: %w", sourceID, locationID, projectID, err)
	}

	if vmwareVMs := resp.GetVmwareVms(); vmwareVMs != nil {
		fmt.Fprintf(w, "Fetched inventory: found %d VMware VM(s)\n", len(vmwareVMs.GetDetails()))
	} else if awsVMs := resp.GetAwsVms(); awsVMs != nil {
		fmt.Fprintf(w, "Fetched inventory: found %d AWS VM(s)\n", len(awsVMs.GetDetails()))
	} else {
		fmt.Fprintf(w, "Fetched inventory for source: %s\n", source)
	}

	return nil
}

// [END vmmigration_v1_vmmigration_fetch_inventory]