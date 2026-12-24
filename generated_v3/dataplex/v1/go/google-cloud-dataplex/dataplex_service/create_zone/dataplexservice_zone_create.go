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

// [START dataplex_v1_dataplexservice_zone_create]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// createZone creates a new Dataplex zone within a lake.
func createZone(ctx context.Context, w io.Writer, locationID string, lakeID string, zoneID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/lakes/%s", projectID, locationID, lakeID)
	zone := &dataplexpb.Zone{
		Type: dataplexpb.Zone_RAW,
		ResourceSpec: &dataplexpb.Zone_ResourceSpec{
			LocationType: dataplexpb.Zone_ResourceSpec_SINGLE_REGION,
		},
	}

	client, err := dataplex.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.CreateZoneRequest{
		Parent: parent,
		ZoneId: zoneID,
		Zone:   zone,
	}

	op, err := client.CreateZone(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateZone failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Zone created: %s\n", resp.GetName())
	return nil
}

// [END dataplex_v1_dataplexservice_zone_create]