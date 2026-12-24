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

// [START container_v1_clustermanager_check_autopilot_compatibility]

import (
	"context"
	"fmt"
	"io"

	container "cloud.google.com/go/container/apiv1"
	containerpb "cloud.google.com/go/container/apiv1/containerpb"
)

// checkAutopilotCompatibility evaluates an existing GKE cluster for Autopilot compatibility.
func checkAutopilotCompatibility(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)

	client, err := container.NewClusterManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClusterManagerClient failed: %w", err)
	}
	defer client.Close()

	req := &containerpb.CheckAutopilotCompatibilityRequest{
		Name: name,
	}

	resp, err := client.CheckAutopilotCompatibility(ctx, req)
	if err != nil {
		return fmt.Errorf("CheckAutopilotCompatibility(project=%q, location=%q, cluster=%q): %w", projectID, locationID, clusterID, err)
	}

	fmt.Fprintf(w, "Compatibility summary: %v\n", resp.GetSummary())
	for _, issue := range resp.GetIssues() {
		fmt.Fprintf(w, "Issue [%s]: %s\n", issue.GetIncompatibilityType(), issue.GetDescription())
	}

	return nil
}

// [END container_v1_clustermanager_check_autopilot_compatibility]
