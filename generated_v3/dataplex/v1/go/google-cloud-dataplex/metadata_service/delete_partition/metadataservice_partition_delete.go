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

// [START dataplex_v1_metadataservice_partition_delete]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// deletePartition deletes a partition resource from a Dataplex entity.
func deletePartition(ctx context.Context, w io.Writer, locationID string, lakeID string, zoneID string, entityID string, partitionID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/lakes/%s/zones/%s/entities/%s/partitions/%s", projectID, locationID, lakeID, zoneID, entityID, partitionID)

	client, err := dataplex.NewMetadataRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewMetadataRESTClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.DeletePartitionRequest{
		Name: name,
	}

	if err := client.DeletePartition(ctx, req); err != nil {
		return fmt.Errorf("DeletePartition: %w", err)
	}

	fmt.Fprintf(w, "Deleted partition: %s\n", name)
	return nil
}

// [END dataplex_v1_metadataservice_partition_delete]