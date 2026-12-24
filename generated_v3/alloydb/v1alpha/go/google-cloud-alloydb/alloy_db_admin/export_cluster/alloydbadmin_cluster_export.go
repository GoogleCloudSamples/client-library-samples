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

// [START alloydb_v1alpha_alloydbadmin_export_cluster]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1alpha"
	alloydbpb "cloud.google.com/go/alloydb/apiv1alpha/alloydbpb"
)

// exportCluster exports data from an AlloyDB cluster to Cloud Storage.
func exportCluster(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, bucketName string) error {
	database := "postgres"
	gcsDestination := &alloydbpb.GcsDestination{
		Uri: fmt.Sprintf("gs://%s/export.sql", bucketName),
	}
	name := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)
	sqlExportOptions := &alloydbpb.ExportClusterRequest_SqlExportOptions{}

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.ExportClusterRequest{
		Name:     name,
		Database: database,
		Destination: &alloydbpb.ExportClusterRequest_GcsDestination{
			GcsDestination: gcsDestination,
		},
		ExportOptions: &alloydbpb.ExportClusterRequest_SqlExportOptions_{
			SqlExportOptions: sqlExportOptions,
		},
	}

	op, err := client.ExportCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("ExportCluster failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Export cluster operation completed: %v\n", resp)
	return nil
}

// [END alloydb_v1alpha_alloydbadmin_export_cluster]