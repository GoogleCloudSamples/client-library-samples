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

// [START dataproc_v1_nodegroupcontroller_nodegroup_get]

import (
	"context"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/option"
)

// getNodeGroup retrieves the specified Dataproc node group.
func getNodeGroup(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, nodeGroupID string) error {
	name := fmt.Sprintf("projects/%s/regions/%s/clusters/%s/nodeGroups/%s", projectID, locationID, clusterID, nodeGroupID)

	endpoint := fmt.Sprintf("%s-dataproc.googleapis.com:443", locationID)
	client, err := dataproc.NewNodeGroupControllerClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewNodeGroupControllerClient failed: %w", err)
	}
	defer client.Close()

	req := &dataprocpb.GetNodeGroupRequest{
		Name: name,
	}

	nodeGroup, err := client.GetNodeGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("GetNodeGroup failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved node group: %s\n", nodeGroup.GetName())
	return nil
}

// [END dataproc_v1_nodegroupcontroller_nodegroup_get]