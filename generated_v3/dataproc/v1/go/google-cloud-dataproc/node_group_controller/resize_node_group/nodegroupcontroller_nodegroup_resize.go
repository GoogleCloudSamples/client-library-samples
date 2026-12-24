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

// [START dataproc_v1_nodegroupcontroller_resize_node_group]

import (
	"context"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/option"
)

// resizeNodeGroup resizes a Dataproc node group to the target instance count.
func resizeNodeGroup(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, nodeGroupID string, size int) error {
	name := fmt.Sprintf("projects/%s/regions/%s/clusters/%s/nodeGroups/%s", projectID, locationID, clusterID, nodeGroupID)

	endpoint := fmt.Sprintf("%s-dataproc.googleapis.com:443", locationID)
	client, err := dataproc.NewNodeGroupControllerClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewNodeGroupControllerClient failed: %w", err)
	}
	defer client.Close()

	req := &dataprocpb.ResizeNodeGroupRequest{
		Name: name,
		Size: int32(size),
	}

	op, err := client.ResizeNodeGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("ResizeNodeGroup failed: %w", err)
	}

	nodeGroup, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated node group: %s\n", nodeGroup.GetName())
	return nil
}

// [END dataproc_v1_nodegroupcontroller_resize_node_group]