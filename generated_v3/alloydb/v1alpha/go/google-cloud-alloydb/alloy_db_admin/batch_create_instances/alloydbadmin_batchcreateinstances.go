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

// [START alloydb_v1alpha_alloydbadmin_instances_batchcreate]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1alpha"
	"cloud.google.com/go/alloydb/apiv1alpha/alloydbpb"
)

// batchCreateInstances creates multiple AlloyDB instances within a cluster in a single batch operation.
func batchCreateInstances(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)

	primaryInstance := &alloydbpb.Instance{
		InstanceType: alloydbpb.Instance_PRIMARY,
		MachineConfig: &alloydbpb.Instance_MachineConfig{
			CpuCount: 2,
		},
	}
	primaryReq := &alloydbpb.CreateInstanceRequest{
		Parent:     parent,
		InstanceId: "example-primary-instance",
		Instance:   primaryInstance,
	}

	readInstance := &alloydbpb.Instance{
		InstanceType: alloydbpb.Instance_READ_POOL,
		MachineConfig: &alloydbpb.Instance_MachineConfig{
			CpuCount: 2,
		},
		ReadPoolConfig: &alloydbpb.Instance_ReadPoolConfig{
			NodeCount: 1,
		},
	}
	readReq := &alloydbpb.CreateInstanceRequest{
		Parent:     parent,
		InstanceId: "example-read-instance",
		Instance:   readInstance,
	}

	requests := &alloydbpb.CreateInstanceRequests{
		CreateInstanceRequests: []*alloydbpb.CreateInstanceRequest{
			primaryReq,
			readReq,
		},
	}

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.BatchCreateInstancesRequest{
		Parent:   parent,
		Requests: requests,
	}

	op, err := client.BatchCreateInstances(ctx, req)
	if err != nil {
		return fmt.Errorf("BatchCreateInstances failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Batch created %d instances:\n", len(resp.GetInstances()))
	for _, inst := range resp.GetInstances() {
		fmt.Fprintf(w, "- %s\n", inst.GetName())
	}

	return nil
}

// [END alloydb_v1alpha_alloydbadmin_instances_batchcreate]
