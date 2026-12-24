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

// [START workloadmanager_v1_workloadmanager_scannedresources_list]

import (
	"context"
	"fmt"
	"io"

	workloadmanager "cloud.google.com/go/workloadmanager/apiv1"
	workloadmanagerpb "cloud.google.com/go/workloadmanager/apiv1/workloadmanagerpb"
	"google.golang.org/api/iterator"
)

// listScannedResources lists the resources scanned by a Workload Manager execution.
func listScannedResources(ctx context.Context, w io.Writer, projectID string, locationID string, evaluationID string, executionID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/evaluations/%s/executions/%s", projectID, locationID, evaluationID, executionID)

	client, err := workloadmanager.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating workloadmanager client: %w", err)
	}
	defer client.Close()

	req := &workloadmanagerpb.ListScannedResourcesRequest{
		Parent: parent,
	}

	var count int
	it := client.ListScannedResources(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing scanned resources for execution %q in location %q of project %q: %w", executionID, locationID, projectID, err)
		}

		fmt.Fprintf(w, "Scanned resource: %s\n", resp.GetResource())
		count++
	}

	if count == 0 {
		fmt.Fprintln(w, "No scanned resources found.")
	}

	return nil
}

// [END workloadmanager_v1_workloadmanager_scannedresources_list]