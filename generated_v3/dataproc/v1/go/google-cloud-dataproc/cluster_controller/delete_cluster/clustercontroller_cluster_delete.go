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

// [START dataproc_v1_clustercontroller_cluster_delete]

import (
	"context"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/option"
)

// deleteCluster deletes a Dataproc cluster in the specified project and region.
func deleteCluster(ctx context.Context, w io.Writer, projectID string, region string, clusterName string) error {
	var opts []option.ClientOption
	if region != "" && region != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dataproc.googleapis.com:443", region)))
	}

	client, err := dataproc.NewClusterControllerClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewClusterControllerClient failed: %w", err)
	}
	defer client.Close()

	req := &dataprocpb.DeleteClusterRequest{
		ProjectId:   projectID,
		Region:      region,
		ClusterName: clusterName,
	}

	op, err := client.DeleteCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteCluster failed: %w", err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Cluster deleted: %s\n", clusterName)

	return nil
}

// [END dataproc_v1_clustercontroller_cluster_delete]