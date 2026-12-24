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

// [START gkemulticloud_v1_attachedclusters_attachedcluster_get]

import (
	"context"
	"fmt"
	"io"

	gkemulticloud "cloud.google.com/go/gkemulticloud/apiv1"
	"cloud.google.com/go/gkemulticloud/apiv1/gkemulticloudpb"
	"google.golang.org/api/option"
)

// getAttachedCluster retrieves details about a GKE Multi-Cloud attached cluster.
func getAttachedCluster(ctx context.Context, w io.Writer, projectID string, locationID string, attachedClusterID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/attachedClusters/%s", projectID, locationID, attachedClusterID)
	endpoint := fmt.Sprintf("%s-gkemulticloud.googleapis.com:443", locationID)

	client, err := gkemulticloud.NewAttachedClustersClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewAttachedClustersClient failed: %w", err)
	}
	defer client.Close()

	req := &gkemulticloudpb.GetAttachedClusterRequest{
		Name: name,
	}

	response, err := client.GetAttachedCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("GetAttachedCluster failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved attached cluster: %s\n", response.GetName())
	fmt.Fprintf(w, "Create Time: %s\n", response.GetCreateTime().AsTime().Format("2006-01-02T15:04:05Z"))
	fmt.Fprintf(w, "Distribution: %s\n", response.GetDistribution())
	fmt.Fprintf(w, "Platform Version: %s\n", response.GetPlatformVersion())
	fmt.Fprintf(w, "State: %s\n", response.GetState())
	return nil
}

// [END gkemulticloud_v1_attachedclusters_attachedcluster_get]