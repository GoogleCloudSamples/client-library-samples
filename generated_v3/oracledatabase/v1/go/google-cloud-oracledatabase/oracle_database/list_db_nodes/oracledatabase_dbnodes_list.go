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

// [START oracledatabase_v1_oracledatabase_dbnodes_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	oracledatabase "cloud.google.com/go/oracledatabase/apiv1"
	"cloud.google.com/go/oracledatabase/apiv1/oracledatabasepb"
	"google.golang.org/api/iterator"
)

// listDbNodes lists the database nodes in a Cloud VM Cluster.
func listDbNodes(ctx context.Context, w io.Writer, projectID string, locationID string, cloudVmClusterID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/cloudVmClusters/%s", projectID, locationID, cloudVmClusterID)
	if cloudVmClusterID == "" {
		fmt.Fprintln(w, "No Cloud VM Cluster ID provided.")
		return nil
	}

	client, err := oracledatabase.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating oracledatabase client: %w", err)
	}
	defer client.Close()

	req := &oracledatabasepb.ListDbNodesRequest{
		Parent: parent,
	}

	it := client.ListDbNodes(ctx, req)
	for {
		dbNode, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing db nodes for cluster %q in location %q in project %q: %w", cloudVmClusterID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Found db node: %s\n", dbNode.GetName())
	}

	return nil
}

// [END oracledatabase_v1_oracledatabase_dbnodes_list]