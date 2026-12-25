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

// [START netapp_v1_netapp_hostgroup_create]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
)

// createHostGroup creates a new NetApp host group.
func createHostGroup(ctx context.Context, w io.Writer, hostGroupID string, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	hostGroup := &netapppb.HostGroup{
		Type:        netapppb.HostGroup_ISCSI_INITIATOR,
		OsType:      netapppb.OsType_LINUX,
		Hosts:       []string{"iqn.1994-05.com.redhat:example-host"},
		Description: "Example host group",
	}

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.CreateHostGroupRequest{
		Parent:      parent,
		HostGroupId: hostGroupID,
		HostGroup:   hostGroup,
	}

	op, err := client.CreateHostGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateHostGroup failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for CreateHostGroup operation failed: %w", err)
	}

	fmt.Fprintf(w, "Host group created: %s\n", resp.GetName())
	return nil
}

// [END netapp_v1_netapp_hostgroup_create]