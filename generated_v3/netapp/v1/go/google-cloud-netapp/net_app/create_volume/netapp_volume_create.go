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

// [START netapp_v1_netapp_volume_create]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
)

// createVolume creates a new NetApp volume in the specified project, location, and storage pool.
func createVolume(ctx context.Context, w io.Writer, volumeID string, projectID string, locationID string, storagePoolID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	volume := &netapppb.Volume{
		ShareName:   "example-share",
		StoragePool: storagePoolID,
		CapacityGib: 100,
		Protocols: []netapppb.Protocols{
			netapppb.Protocols_NFSV3,
		},
	}

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.CreateVolumeRequest{
		Parent:   parent,
		VolumeId: volumeID,
		Volume:   volume,
	}

	op, err := client.CreateVolume(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateVolume failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created volume: %s\n", resp.GetName())
	return nil
}

// [END netapp_v1_netapp_volume_create]