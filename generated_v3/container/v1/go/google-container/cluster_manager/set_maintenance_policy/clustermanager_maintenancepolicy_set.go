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

// [START container_v1_clustermanager_set_maintenance_policy]

import (
	"context"
	"fmt"
	"io"
	"strings"
	"time"

	container "cloud.google.com/go/container/apiv1"
	containerpb "cloud.google.com/go/container/apiv1/containerpb"
)

// setMaintenancePolicy updates the maintenance policy for a GKE cluster.
func setMaintenancePolicy(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string) error {
	client, err := container.NewClusterManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClusterManagerClient failed: %w", err)
	}
	defer client.Close()

	clusterName := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)

	// Retrieve the existing cluster to obtain the current maintenance policy resource version.
	cluster, err := client.GetCluster(ctx, &containerpb.GetClusterRequest{
		Name: clusterName,
	})
	if err != nil {
		return fmt.Errorf("GetCluster failed: %w", err)
	}

	var resourceVersion string
	if cluster.GetMaintenancePolicy() != nil {
		resourceVersion = cluster.GetMaintenancePolicy().GetResourceVersion()
	}

	dailyWindow := &containerpb.DailyMaintenanceWindow{
		StartTime: "03:00",
	}
	maintenancePolicy := &containerpb.MaintenancePolicy{
		Window: &containerpb.MaintenanceWindow{
			Policy: &containerpb.MaintenanceWindow_DailyMaintenanceWindow{
				DailyMaintenanceWindow: dailyWindow,
			},
		},
		ResourceVersion: resourceVersion,
	}

	req := &containerpb.SetMaintenancePolicyRequest{
		Name:              clusterName,
		MaintenancePolicy: maintenancePolicy,
	}

	op, err := client.SetMaintenancePolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("SetMaintenancePolicy failed: %w", err)
	}

	opName := op.GetName()
	if !strings.HasPrefix(opName, "projects/") {
		opName = fmt.Sprintf("projects/%s/locations/%s/operations/%s", projectID, locationID, opName)
	}

	// Wait for the operation to complete.
	for {
		opResp, err := client.GetOperation(ctx, &containerpb.GetOperationRequest{
			Name: opName,
		})
		if err != nil {
			return fmt.Errorf("GetOperation failed: %w", err)
		}
		if opResp.GetStatus() == containerpb.Operation_DONE {
			break
		}
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(5 * time.Second):
		}
	}

	fmt.Fprintf(w, "Maintenance policy set successfully for cluster: %s\n", clusterID)
	return nil
}

// [END container_v1_clustermanager_set_maintenance_policy]