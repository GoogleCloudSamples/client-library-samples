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

// [START dataproc_v1_clustercontroller_stop_cluster]
import (
	"context"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/option"
)

// stopCluster stops a running Dataproc cluster in a project and region.
func stopCluster(ctx context.Context, w io.Writer, projectID string, region string, clusterName string) error {
	// Dataproc requires the regional endpoint for operations outside the global region.
	endpoint := fmt.Sprintf("%s-dataproc.googleapis.com:443", region)
	client, err := dataproc.NewClusterControllerClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClusterControllerClient failed: %w", err)
	}
	defer client.Close()

	req := &dataprocpb.StopClusterRequest{
		ProjectId:   projectID,
		Region:      region,
		ClusterName: clusterName,
	}

	op, err := client.StopCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("StopCluster failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("StopCluster operation waiting failed: %w", err)
	}

	fmt.Fprintf(w, "Cluster stopped successfully: %s (State: %s)\n", resp.GetClusterName(), resp.GetStatus().GetState())
	return nil
}

// [END dataproc_v1_clustercontroller_stop_cluster]