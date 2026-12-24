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

// [START gkemulticloud_v1_attachedclusters_attachedclusters_list]

import (
	"context"
	"fmt"
	"io"

	gkemulticloud "cloud.google.com/go/gkemulticloud/apiv1"
	"cloud.google.com/go/gkemulticloud/apiv1/gkemulticloudpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listAttachedClusters lists the attached clusters in a project and location.
func listAttachedClusters(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	endpoint := fmt.Sprintf("%s-gkemulticloud.googleapis.com:443", locationID)

	client, err := gkemulticloud.NewAttachedClustersClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewAttachedClustersClient failed: %w", err)
	}
	defer client.Close()

	req := &gkemulticloudpb.ListAttachedClustersRequest{
		Parent: parent,
	}

	count := 0
	it := client.ListAttachedClusters(ctx, req)
	for {
		cluster, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate attached clusters: %w", err)
		}
		fmt.Fprintf(w, "Cluster: %s\n", cluster.GetName())
		count++
	}
	if count == 0 {
		fmt.Fprintf(w, "No attached clusters found in %s.\n", parent)
	}

	return nil
}

// [END gkemulticloud_v1_attachedclusters_attachedclusters_list]
