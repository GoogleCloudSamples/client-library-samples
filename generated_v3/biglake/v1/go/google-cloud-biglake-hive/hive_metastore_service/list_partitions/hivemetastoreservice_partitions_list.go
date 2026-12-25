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

// [START biglake_v1_hivemetastoreservice_partitions_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/hive/apiv1"
	hivepb "cloud.google.com/go/biglake/hive/apiv1/hivepb"
)

// listPartitions retrieves partitions from a specified table.
func listPartitions(ctx context.Context, w io.Writer, projectID string, catalogID string, databaseID string, tableID string) error {
	parent := fmt.Sprintf("projects/%s/catalogs/%s/databases/%s/tables/%s", projectID, catalogID, databaseID, tableID)

	client, err := biglake.NewHiveMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("biglake.NewHiveMetastoreClient: %w", err)
	}
	defer client.Close()

	req := &hivepb.ListPartitionsRequest{
		Parent: parent,
	}

	stream, err := client.ListPartitions(ctx, req)
	if err != nil {
		return fmt.Errorf("client.ListPartitions: %w", err)
	}

	for {
		resp, err := stream.Recv()
		if errors.Is(err, io.EOF) {
			break
		}
		if err != nil {
			return fmt.Errorf("stream.Recv: %w", err)
		}

		for _, partition := range resp.GetPartitions() {
			fmt.Fprintf(w, "Retrieved partition: values=%v, location_uri=%s\n", partition.GetValues(), partition.GetStorageDescriptor().GetLocationUri())
		}
	}

	return nil
}

// [END biglake_v1_hivemetastoreservice_partitions_list]
