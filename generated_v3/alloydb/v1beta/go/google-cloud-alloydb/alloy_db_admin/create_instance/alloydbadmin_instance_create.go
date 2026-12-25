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

// [START alloydb_v1beta_alloydbadmin_instance_create]

import (
	"context"
	"fmt"
	"io"
	"time"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	"cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// createInstance creates a primary AlloyDB instance in the specified cluster.
func createInstance(ctx context.Context, w io.Writer, instanceID string, projectID string, locationID string, clusterID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)
	instance := &alloydbpb.Instance{
		InstanceType: alloydbpb.Instance_PRIMARY,
		MachineConfig: &alloydbpb.Instance_MachineConfig{
			CpuCount: 2,
		},
	}

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.CreateInstanceRequest{
		Parent:     parent,
		InstanceId: instanceID,
		Instance:   instance,
	}

	op, err := client.CreateInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateInstance failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for instance creation failed: %w", err)
	}

	fmt.Fprintf(w, "Resource ID: %s\n", resp.GetName())
	if resp.GetDisplayName() != "" {
		fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
	}
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", resp.GetCreateTime().AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Instance Type: %s\n", resp.GetInstanceType().String())
	fmt.Fprintf(w, "IP Address: %s\n", resp.GetIpAddress())
	fmt.Fprintf(w, "State: %s\n", resp.GetState().String())
	return nil
}

// [END alloydb_v1beta_alloydbadmin_instance_create]