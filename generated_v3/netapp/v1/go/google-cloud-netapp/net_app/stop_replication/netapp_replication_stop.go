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

// [START netapp_v1_netapp_stop_replication]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
)

// stopReplication stops an active NetApp volume replication.
func stopReplication(ctx context.Context, w io.Writer, projectID string, locationID string, volumeID string, replicationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/volumes/%s/replications/%s", projectID, locationID, volumeID, replicationID)

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.StopReplicationRequest{
		Name: name,
	}

	op, err := client.StopReplication(ctx, req)
	if err != nil {
		return fmt.Errorf("unable to stop replication: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("unable to wait for replication to stop: %w", err)
	}

	fmt.Fprintf(w, "Stopped replication: %s\n", resp.GetName())
	return nil
}

// [END netapp_v1_netapp_stop_replication]