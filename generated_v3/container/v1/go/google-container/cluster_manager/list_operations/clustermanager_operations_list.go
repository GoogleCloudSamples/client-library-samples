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

// [START container_v1_clustermanager_operations_list]

import (
	"context"
	"fmt"
	"io"

	container "cloud.google.com/go/container/apiv1"
	"cloud.google.com/go/container/apiv1/containerpb"
)

// listOperations lists operations in a Google Kubernetes Engine project and location.
func listOperations(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := container.NewClusterManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ClusterManagerClient: %w", err)
	}
	defer client.Close()

	req := &containerpb.ListOperationsRequest{
		Parent: parent,
	}

	resp, err := client.ListOperations(ctx, req)
	if err != nil {
		return fmt.Errorf("listing operations in location %q for project %q: %w", locationID, projectID, err)
	}

	for _, op := range resp.GetOperations() {
		fmt.Fprintf(w, "Operation: %s, Type: %s, Status: %s\n", op.GetName(), op.GetOperationType(), op.GetStatus())
	}

	return nil
}

// [END container_v1_clustermanager_operations_list]