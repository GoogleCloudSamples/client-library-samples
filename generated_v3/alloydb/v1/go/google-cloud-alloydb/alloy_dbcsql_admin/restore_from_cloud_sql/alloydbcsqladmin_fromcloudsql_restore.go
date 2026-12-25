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

// [START alloydb_v1_alloydbcsqladmin_restore_from_cloud_sql]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1"
	alloydbpb "cloud.google.com/go/alloydb/apiv1/alloydbpb"
)

// restoreFromCloudSql restores an AlloyDB cluster from a Cloud SQL backup.
func restoreFromCloudSql(ctx context.Context, w io.Writer, clusterID string, projectID string, locationID string, networkID string, cloudSQLInstanceID string, backupRunID int64) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	cluster := &alloydbpb.Cluster{
		NetworkConfig: &alloydbpb.Cluster_NetworkConfig{
			Network: fmt.Sprintf("projects/%s/global/networks/%s", projectID, networkID),
		},
	}
	cloudsqlBackupRunSource := &alloydbpb.CloudSQLBackupRunSource{
		Project:     projectID,
		InstanceId:  cloudSQLInstanceID,
		BackupRunId: backupRunID,
	}

	client, err := alloydb.NewAlloyDBCSQLAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBCSQLAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.RestoreFromCloudSQLRequest{
		Parent:    parent,
		ClusterId: clusterID,
		Cluster:   cluster,
		Source: &alloydbpb.RestoreFromCloudSQLRequest_CloudsqlBackupRunSource{
			CloudsqlBackupRunSource: cloudsqlBackupRunSource,
		},
	}

	op, err := client.RestoreFromCloudSQL(ctx, req)
	if err != nil {
		return fmt.Errorf("RestoreFromCloudSQL failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for RestoreFromCloudSQL operation failed: %w", err)
	}

	fmt.Fprintf(w, "Cluster restored successfully: %s\n", resp.GetName())
	return nil
}

// [END alloydb_v1_alloydbcsqladmin_restore_from_cloud_sql]
