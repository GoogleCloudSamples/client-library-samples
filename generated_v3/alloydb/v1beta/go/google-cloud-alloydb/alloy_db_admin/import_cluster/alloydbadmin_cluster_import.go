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

// [START alloydb_v1beta_alloydbadmin_import_cluster]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	"cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// importCluster imports data into an AlloyDB cluster from Cloud Storage.
func importCluster(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, gcsURI string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.ImportClusterRequest{
		Name:     name,
		GcsUri:   gcsURI,
		Database: "postgres",
		ImportOptions: &alloydbpb.ImportClusterRequest_SqlImportOptions_{
			SqlImportOptions: &alloydbpb.ImportClusterRequest_SqlImportOptions{},
		},
	}

	op, err := client.ImportCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportCluster failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Cluster imported successfully. Bytes downloaded: %d\n", resp.GetBytesDownloaded())
	return nil
}

// [END alloydb_v1beta_alloydbadmin_import_cluster]