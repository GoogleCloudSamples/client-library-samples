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

// [START biglake_v1beta_hivemetastoreservice_partitions_batchupdate]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/hive/apiv1beta"
	hivepb "cloud.google.com/go/biglake/hive/apiv1beta/hivepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// batchUpdatePartitions updates partitions in a Hive table in BigLake Metastore.
func batchUpdatePartitions(ctx context.Context, w io.Writer, projectID string, catalogID string, databaseID string, tableID string) error {
	parent := fmt.Sprintf("projects/%s/catalogs/%s/databases/%s/tables/%s", projectID, catalogID, databaseID, tableID)

	targetPartition := &hivepb.Partition{
		Values: []string{"2025-01-01"},
		Parameters: map[string]string{
			"status": "active",
		},
	}
	requests := []*hivepb.UpdatePartitionRequest{
		{
			Partition: targetPartition,
			UpdateMask: &fieldmaskpb.FieldMask{
				Paths: []string{"parameters"},
			},
		},
	}

	client, err := biglake.NewHiveMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewHiveMetastoreClient failed: %w", err)
	}
	defer client.Close()

	req := &hivepb.BatchUpdatePartitionsRequest{
		Parent:   parent,
		Requests: requests,
	}

	resp, err := client.BatchUpdatePartitions(ctx, req)
	if err != nil {
		return fmt.Errorf("BatchUpdatePartitions failed: %w", err)
	}

	fmt.Fprintf(w, "Updated %d partitions.\n", len(resp.GetPartitions()))
	return nil
}

// [END biglake_v1beta_hivemetastoreservice_partitions_batchupdate]