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

// [START container_v1_clustermanager_set_node_pool_size]

import (
	"context"
	"fmt"
	"io"
	"strconv"
	"strings"
	"time"

	container "cloud.google.com/go/container/apiv1"
	containerpb "cloud.google.com/go/container/apiv1/containerpb"
)

// setNodePoolSize resizes an existing node pool in a Google Kubernetes Engine cluster.
func setNodePoolSize(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, nodePoolID string, nodeCount string) error {
	count, err := strconv.Atoi(nodeCount)
	if err != nil {
		return fmt.Errorf("strconv.Atoi: %w", err)
	}

	name := fmt.Sprintf("projects/%s/locations/%s/clusters/%s/nodePools/%s", projectID, locationID, clusterID, nodePoolID)

	client, err := container.NewClusterManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClusterManagerClient: %w", err)
	}
	defer client.Close()

	req := &containerpb.SetNodePoolSizeRequest{
		Name:      name,
		NodeCount: int32(count),
	}

	resp, err := client.SetNodePoolSize(ctx, req)
	if err != nil {
		return fmt.Errorf("SetNodePoolSize: %w", err)
	}

	// Poll until the long-running operation reaches completion.
	opName := resp.GetName()
	if !strings.HasPrefix(opName, "projects/") {
		opName = fmt.Sprintf("projects/%s/locations/%s/operations/%s", projectID, locationID, opName)
	}

	for resp.GetStatus() != containerpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(5 * time.Second):
		}

		op, err := client.GetOperation(ctx, &containerpb.GetOperationRequest{
			Name: opName,
		})
		if err != nil {
			return fmt.Errorf("GetOperation: %w", err)
		}
		resp = op
	}

	if resp.GetError() != nil {
		return fmt.Errorf("SetNodePoolSize operation failed: %v", resp.GetError())
	}

	fmt.Fprintf(w, "Node pool size change completed: %s (status: %s)\n", resp.GetName(), resp.GetStatus())
	return nil
}

// [END container_v1_clustermanager_set_node_pool_size]