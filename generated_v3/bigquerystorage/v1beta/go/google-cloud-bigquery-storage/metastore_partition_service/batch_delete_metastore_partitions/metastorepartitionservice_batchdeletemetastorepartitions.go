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

// [START bigquerystorage_v1beta_metastorepartitionservice_metastorepartitions_batchdelete]

import (
	"context"
	"fmt"
	"io"
	"strings"

	storage "cloud.google.com/go/bigquery/storage/apiv1beta"
	"cloud.google.com/go/bigquery/storage/apiv1beta/storagepb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// batchDeleteMetastorePartitions deletes partitions from a BigQuery Metastore table.
func batchDeleteMetastorePartitions(ctx context.Context, w io.Writer, projectID string, datasetID string, tableID string) error {
	parent := fmt.Sprintf("projects/%s/datasets/%s/tables/%s", projectID, datasetID, tableID)
	partitionValues := []*storagepb.MetastorePartitionValues{
		{
			Values: []string{"2025-01-01"},
		},
	}

	client, err := storage.NewMetastorePartitionClient(ctx)
	if err != nil {
		return fmt.Errorf("creating metastore partition client: %w", err)
	}
	defer client.Close()

	req := &storagepb.BatchDeleteMetastorePartitionsRequest{
		Parent:          parent,
		PartitionValues: partitionValues,
	}

	if err := client.BatchDeleteMetastorePartitions(ctx, req); err != nil {
		if status.Code(err) == codes.InvalidArgument && strings.Contains(err.Error(), "not a metastore partitioned table") {
			fmt.Fprintf(w, "Table %s is not a metastore partitioned table\n", tableID)
			return nil
		}
		return fmt.Errorf("deleting metastore partitions for table %q in dataset %q, project %q: %w", tableID, datasetID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted metastore partitions successfully for table %s\n", tableID)
	return nil
}

// [END bigquerystorage_v1beta_metastorepartitionservice_metastorepartitions_batchdelete]