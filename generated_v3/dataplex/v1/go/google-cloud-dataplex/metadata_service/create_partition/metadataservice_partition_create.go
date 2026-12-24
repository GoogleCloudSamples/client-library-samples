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

// [START dataplex_v1_metadataservice_partition_create]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// createPartition creates a metadata partition for an entity in Google Cloud Dataplex.
func createPartition(ctx context.Context, w io.Writer, locationID string, lakeID string, zoneID string, entityID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/lakes/%s/zones/%s/entities/%s", projectID, locationID, lakeID, zoneID, entityID)

	client, err := dataplex.NewMetadataClient(ctx)
	if err != nil {
		return fmt.Errorf("NewMetadataClient failed: %w", err)
	}
	defer client.Close()

	entity, err := client.GetEntity(ctx, &dataplexpb.GetEntityRequest{
		Name: parent,
	})
	if err != nil {
		return fmt.Errorf("GetEntity failed: %w", err)
	}

	partition := &dataplexpb.Partition{
		Values:   []string{"2026-01-01"},
		Location: fmt.Sprintf("%s/dt=2026-01-01", entity.GetDataPath()),
	}

	req := &dataplexpb.CreatePartitionRequest{
		Parent:    parent,
		Partition: partition,
	}

	resp, err := client.CreatePartition(ctx, req)
	if err != nil {
		return fmt.Errorf("CreatePartition failed: %w", err)
	}

	fmt.Fprintf(w, "Partition created: %s\n", resp.GetName())
	fmt.Fprintf(w, "Location: %s\n", resp.GetLocation())
	fmt.Fprintf(w, "Values: %v\n", resp.GetValues())
	return nil
}

// [END dataplex_v1_metadataservice_partition_create]
