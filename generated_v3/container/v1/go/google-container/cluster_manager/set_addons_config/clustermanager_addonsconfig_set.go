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

// [START container_v1_clustermanager_set_addons_config]

import (
	"context"
	"fmt"
	"io"
	"strings"
	"time"

	container "cloud.google.com/go/container/apiv1"
	"cloud.google.com/go/container/apiv1/containerpb"
)

// setAddonsConfig updates the addons configuration for an existing Google Kubernetes Engine cluster.
func setAddonsConfig(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string) error {
	client, err := container.NewClusterManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClusterManagerClient failed: %w", err)
	}
	defer client.Close()

	clusterName := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)

	// Fetch the existing cluster to preserve existing addon configurations.
	cluster, err := client.GetCluster(ctx, &containerpb.GetClusterRequest{
		Name: clusterName,
	})
	if err != nil {
		return fmt.Errorf("GetCluster failed: %w", err)
	}

	addonsConfig := cluster.GetAddonsConfig()
	if addonsConfig == nil {
		addonsConfig = &containerpb.AddonsConfig{}
	}

	// Update the target addon while leaving other settings intact.
	addonsConfig.DnsCacheConfig = &containerpb.DnsCacheConfig{
		Enabled: true,
	}

	req := &containerpb.SetAddonsConfigRequest{
		Name:         clusterName,
		AddonsConfig: addonsConfig,
	}

	op, err := client.SetAddonsConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("SetAddonsConfig failed: %w", err)
	}

	opName := op.GetName()
	if !strings.HasPrefix(opName, "projects/") {
		opName = fmt.Sprintf("projects/%s/locations/%s/operations/%s", projectID, locationID, opName)
	}

	// Wait for the long-running operation to complete.
	for op.GetStatus() != containerpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(5 * time.Second):
		}

		op, err = client.GetOperation(ctx, &containerpb.GetOperationRequest{
			Name: opName,
		})
		if err != nil {
			return fmt.Errorf("GetOperation failed: %w", err)
		}
	}

	if opErr := op.GetError(); opErr != nil {
		return fmt.Errorf("SetAddonsConfig operation failed: %s", opErr.GetMessage())
	}

	fmt.Fprintf(w, "Cluster addons updated successfully: %s\n", clusterName)
	return nil
}

// [END container_v1_clustermanager_set_addons_config]