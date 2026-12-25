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

// [START alloydb_v1alpha_alloydbadmin_cluster_create]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1alpha"
	alloydbpb "cloud.google.com/go/alloydb/apiv1alpha/alloydbpb"
)

// createCluster creates a new AlloyDB cluster within the specified project and region.
func createCluster(ctx context.Context, w io.Writer, clusterID string, projectID string, locationID string, networkID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	cluster := &alloydbpb.Cluster{
		NetworkConfig: &alloydbpb.Cluster_NetworkConfig{
			Network: fmt.Sprintf("projects/%s/global/networks/%s", projectID, networkID),
		},
		InitialUser: &alloydbpb.UserPassword{
			Password: "example-password",
		},
	}

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.CreateClusterRequest{
		Parent:    parent,
		ClusterId: clusterID,
		Cluster:   cluster,
	}

	op, err := client.CreateCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateCluster failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created cluster: %s\n", resp.GetName())
	return nil
}

// [END alloydb_v1alpha_alloydbadmin_cluster_create]