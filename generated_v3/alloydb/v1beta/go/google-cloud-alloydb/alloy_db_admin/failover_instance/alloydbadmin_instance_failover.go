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

// [START alloydb_v1beta_alloydbadmin_failover_instance]

import (
	"context"
	"fmt"
	"io"
	"time"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	"cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// failoverInstance triggers a failover on an existing AlloyDB instance.
func failoverInstance(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, instanceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/clusters/%s/instances/%s", projectID, locationID, clusterID, instanceID)

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.FailoverInstanceRequest{
		Name: name,
	}

	op, err := client.FailoverInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("FailoverInstance failed: %w", err)
	}

	// Wait for the long-running failover operation to complete.
	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Instance failover completed: %s\n", resp.GetName())
	if resp.GetDisplayName() != "" {
		fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
	}
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", resp.GetCreateTime().AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Availability Type: %s\n", resp.GetAvailabilityType())
	fmt.Fprintf(w, "Instance Type: %s\n", resp.GetInstanceType())
	fmt.Fprintf(w, "State: %s\n", resp.GetState())

	return nil
}

// [END alloydb_v1beta_alloydbadmin_failover_instance]