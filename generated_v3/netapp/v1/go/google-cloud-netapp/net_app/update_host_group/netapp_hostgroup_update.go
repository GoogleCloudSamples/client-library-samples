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

// [START netapp_v1_netapp_hostgroup_update]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateHostGroup updates an existing host group's description.
func updateHostGroup(ctx context.Context, w io.Writer, locationID string, hostGroupID string, projectID string) error {
	hostGroup := &netapppb.HostGroup{
		Name:        fmt.Sprintf("projects/%s/locations/%s/hostGroups/%s", projectID, locationID, hostGroupID),
		Description: "Updated host group description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Client: %w", err)
	}
	defer client.Close()

	req := &netapppb.UpdateHostGroupRequest{
		UpdateMask: updateMask,
		HostGroup:  hostGroup,
	}

	op, err := client.UpdateHostGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("updating host group %q in location %q and project %q: %w", hostGroupID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for host group %q update in location %q and project %q: %w", hostGroupID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated host group: %s\n", resp.GetName())
	return nil
}

// [END netapp_v1_netapp_hostgroup_update]