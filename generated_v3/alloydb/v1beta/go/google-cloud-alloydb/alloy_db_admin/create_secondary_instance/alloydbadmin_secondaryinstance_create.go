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

// [START alloydb_v1beta_alloydbadmin_secondaryinstance_create]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	"cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// createSecondaryInstance creates a secondary AlloyDB instance in a secondary cluster.
func createSecondaryInstance(ctx context.Context, w io.Writer, instanceID string, projectID string, locationID string, clusterID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)
	instance := &alloydbpb.Instance{
		InstanceType: alloydbpb.Instance_SECONDARY,
	}

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.CreateSecondaryInstanceRequest{
		Parent:     parent,
		InstanceId: instanceID,
		Instance:   instance,
	}

	op, err := client.CreateSecondaryInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("failed to create secondary instance: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for secondary instance creation failed: %w", err)
	}

	fmt.Fprintf(w, "Resource ID: %s\n", resp.GetName())
	fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", resp.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "Instance Type: %s\n", resp.GetInstanceType())
	fmt.Fprintf(w, "State: %s\n", resp.GetState())
	fmt.Fprintf(w, "UID: %s\n", resp.GetUid())
	return nil
}

// [END alloydb_v1beta_alloydbadmin_secondaryinstance_create]