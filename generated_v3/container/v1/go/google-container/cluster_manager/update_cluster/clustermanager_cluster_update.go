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

// [START container_v1_clustermanager_cluster_update]

import (
	"context"
	"fmt"
	"io"

	container "cloud.google.com/go/container/apiv1"
	containerpb "cloud.google.com/go/container/apiv1/containerpb"
)

// updateCluster updates configuration settings for an existing GKE cluster.
func updateCluster(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)
	update := &containerpb.ClusterUpdate{
		DesiredMonitoringService: "monitoring.googleapis.com/kubernetes",
	}

	client, err := container.NewClusterManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClusterManagerClient failed: %w", err)
	}
	defer client.Close()

	req := &containerpb.UpdateClusterRequest{
		Name:   name,
		Update: update,
	}

	op, err := client.UpdateCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateCluster failed: %w", err)
	}

	fmt.Fprintf(w, "Cluster update operation started: %s\n", op.GetName())
	return nil
}

// [END container_v1_clustermanager_cluster_update]