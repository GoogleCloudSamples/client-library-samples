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

// [START dataproc_v1_clustercontroller_cluster_create]

import (
	"context"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/option"
)

// createCluster creates a Dataproc cluster in the specified region.
func createCluster(ctx context.Context, w io.Writer, projectID string, region string) error {
	endpoint := fmt.Sprintf("%s-dataproc.googleapis.com:443", region)
	client, err := dataproc.NewClusterControllerClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("dataproc.NewClusterControllerClient: %w", err)
	}
	defer client.Close()

	masterConfig := &dataprocpb.InstanceGroupConfig{
		NumInstances:   1,
		MachineTypeUri: "n1-standard-2",
	}
	workerConfig := &dataprocpb.InstanceGroupConfig{
		NumInstances:   2,
		MachineTypeUri: "n1-standard-2",
	}
	clusterConfig := &dataprocpb.ClusterConfig{
		MasterConfig: masterConfig,
		WorkerConfig: workerConfig,
	}
	cluster := &dataprocpb.Cluster{
		ProjectId:   projectID,
		ClusterName: "example-cluster",
		Config:      clusterConfig,
	}

	req := &dataprocpb.CreateClusterRequest{
		ProjectId: projectID,
		Region:    region,
		Cluster:   cluster,
	}

	op, err := client.CreateCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateCluster: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("op.Wait: %w", err)
	}

	fmt.Fprintf(w, "Cluster created successfully: %s\n", resp.GetClusterName())
	return nil
}

// [END dataproc_v1_clustercontroller_cluster_create]