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

// [START redis_v1_cloudrediscluster_backup_cluster]

import (
	"context"
	"fmt"
	"io"

	cluster "cloud.google.com/go/redis/cluster/apiv1"
	"cloud.google.com/go/redis/cluster/apiv1/clusterpb"
)

// backupCluster creates a backup of an existing Redis cluster.
func backupCluster(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)

	client, err := cluster.NewCloudRedisClusterClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudRedisClusterClient: %w", err)
	}
	defer client.Close()

	req := &clusterpb.BackupClusterRequest{
		Name: name,
	}

	op, err := client.BackupCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("backing up cluster %q in location %q and project %q: %w", clusterID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for backup of cluster %q in location %q and project %q: %w", clusterID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Backup completed for cluster: %s\n", resp.GetName())
	return nil
}

// [END redis_v1_cloudrediscluster_backup_cluster]