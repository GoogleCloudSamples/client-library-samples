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

// [START dataproc_v1_clustercontroller_cluster_get]

import (
	"context"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/option"
)

// getCluster retrieves the details of a Dataproc cluster.
func getCluster(ctx context.Context, w io.Writer, projectID string, region string, clusterName string) error {
	// Dataproc API requires regional endpoints for regional requests.
	endpoint := fmt.Sprintf("%s-dataproc.googleapis.com:443", region)
	client, err := dataproc.NewClusterControllerClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClusterControllerClient failed: %w", err)
	}
	defer client.Close()

	req := &dataprocpb.GetClusterRequest{
		ProjectId:   projectID,
		Region:      region,
		ClusterName: clusterName,
	}

	cluster, err := client.GetCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("GetCluster failed: %w", err)
	}

	fmt.Fprintf(w, "Cluster: %s\n", cluster.GetClusterName())
	fmt.Fprintf(w, "Status: %s\n", cluster.GetStatus().GetState())

	return nil
}

// [END dataproc_v1_clustercontroller_cluster_get]