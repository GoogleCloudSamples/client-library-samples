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

// [START biglake_v1_hivemetastoreservice_partitions_batchcreate]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/hive/apiv1"
	hivepb "cloud.google.com/go/biglake/hive/apiv1/hivepb"
)

// Use the BatchCreatePartitions method.
func batchCreatePartitions(ctx context.Context, w io.Writer, projectID string, catalogID string, databaseID string, tableID string) error {
	parent := fmt.Sprintf("projects/%s/catalogs/%s/databases/%s/tables/%s", projectID, catalogID, databaseID, tableID)
	requests := []*hivepb.CreatePartitionRequest{
		{
			Parent: parent,
			Partition: &hivepb.Partition{
				Values: []string{"2025-01-01"},
			},
		},
		{
			Parent: parent,
			Partition: &hivepb.Partition{
				Values: []string{"2025-01-02"},
			},
		},
	}

	client, err := biglake.NewHiveMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewHiveMetastoreClient failed: %w", err)
	}
	defer client.Close()

	req := &hivepb.BatchCreatePartitionsRequest{
		Parent:   parent,
		Requests: requests,
	}

	resp, err := client.BatchCreatePartitions(ctx, req)
	if err != nil {
		return fmt.Errorf("BatchCreatePartitions failed: %w", err)
	}

	fmt.Fprintf(w, "Created %d partitions.\n", len(resp.GetPartitions()))
	for _, partition := range resp.GetPartitions() {
		fmt.Fprintf(w, "Partition values: %v\n", partition.GetValues())
	}

	return nil
}

// [END biglake_v1_hivemetastoreservice_partitions_batchcreate]