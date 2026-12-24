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

// [START alloydb_v1alpha_alloydbadmin_promote_cluster]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1alpha"
	alloydbpb "cloud.google.com/go/alloydb/apiv1alpha/alloydbpb"
)

// promoteCluster promotes a secondary AlloyDB cluster to a primary cluster.
func promoteCluster(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.PromoteClusterRequest{
		Name: name,
	}

	op, err := client.PromoteCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("PromoteCluster (project=%s, location=%s, cluster=%s) failed: %w", projectID, locationID, clusterID, err)
	}

	// PromoteCluster is a long-running operation; wait for it to complete.
	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait (project=%s, location=%s, cluster=%s) failed: %w", projectID, locationID, clusterID, err)
	}

	fmt.Fprintf(w, "Promoted cluster: %s\n", resp.GetName())
	fmt.Fprintf(w, "Cluster type: %s\n", resp.GetClusterType())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create time: %s\n", resp.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "State: %s\n", resp.GetState())

	return nil
}

// [END alloydb_v1alpha_alloydbadmin_promote_cluster]