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

// [START netapp_v1_netapp_switch_active_replica_zone]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
)

// switchActiveReplicaZone switches the active and replica zones for a regional storage pool.
func switchActiveReplicaZone(ctx context.Context, w io.Writer, projectID string, locationID string, storagePoolID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/storagePools/%s", projectID, locationID, storagePoolID)

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.SwitchActiveReplicaZoneRequest{
		Name: name,
	}

	op, err := client.SwitchActiveReplicaZone(ctx, req)
	if err != nil {
		return fmt.Errorf("SwitchActiveReplicaZone failed: %w", err)
	}

	pool, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Switched active replica zone for storage pool: %s\n", pool.GetName())
	return nil
}

// [END netapp_v1_netapp_switch_active_replica_zone]