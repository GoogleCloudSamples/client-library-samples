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

// [START networkmanagement_v1_vpcflowlogsservice_vpcflowlogsconfig_delete]

import (
	"context"
	"fmt"
	"io"

	networkmanagement "cloud.google.com/go/networkmanagement/apiv1"
	networkmanagementpb "cloud.google.com/go/networkmanagement/apiv1/networkmanagementpb"
)

// deleteVpcFlowLogsConfig deletes an existing VPC Flow Logs configuration.
func deleteVpcFlowLogsConfig(ctx context.Context, w io.Writer, projectID string, vpcFlowLogsConfigID string) error {
	name := fmt.Sprintf("projects/%s/locations/global/vpcFlowLogsConfigs/%s", projectID, vpcFlowLogsConfigID)

	client, err := networkmanagement.NewVpcFlowLogsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewVpcFlowLogsClient failed: %w", err)
	}
	defer client.Close()

	req := &networkmanagementpb.DeleteVpcFlowLogsConfigRequest{
		Name: name,
	}

	op, err := client.DeleteVpcFlowLogsConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteVpcFlowLogsConfig failed: %w", err)
	}

	// DeleteVpcFlowLogsConfig is a long-running operation; wait for it to complete.
	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted VPC Flow Logs configuration: %s\n", name)
	return nil
}

// [END networkmanagement_v1_vpcflowlogsservice_vpcflowlogsconfig_delete]