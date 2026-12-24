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

// [START alloydb_v1beta_alloydbadmin_restore_cluster]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	"cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// restoreCluster restores an AlloyDB cluster from an existing backup.
func restoreCluster(ctx context.Context, w io.Writer, clusterID string, projectID string, locationID string, backupID string, networkID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	cluster := &alloydbpb.Cluster{
		Network: fmt.Sprintf("projects/%s/global/networks/%s", projectID, networkID),
	}
	backupSource := &alloydbpb.BackupSource{
		BackupName: fmt.Sprintf("projects/%s/locations/%s/backups/%s", projectID, locationID, backupID),
	}

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.RestoreClusterRequest{
		Parent:    parent,
		ClusterId: clusterID,
		Cluster:   cluster,
		Source: &alloydbpb.RestoreClusterRequest_BackupSource{
			BackupSource: backupSource,
		},
	}

	op, err := client.RestoreCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("failed to restore cluster: %w", err)
	}

	// Long-running restore operations require waiting until completion.
	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("failed to wait for cluster restore operation: %w", err)
	}

	fmt.Fprintf(w, "Cluster restored: %s\n", resp.GetName())
	return nil
}

// [END alloydb_v1beta_alloydbadmin_restore_cluster]
