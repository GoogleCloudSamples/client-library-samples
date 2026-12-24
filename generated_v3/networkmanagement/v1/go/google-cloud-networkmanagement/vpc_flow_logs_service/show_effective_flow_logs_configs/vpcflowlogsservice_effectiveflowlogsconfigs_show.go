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

// [START networkmanagement_v1_vpcflowlogsservice_show_effective_flow_logs_configs]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/networkmanagement/apiv1"
	"cloud.google.com/go/networkmanagement/apiv1/networkmanagementpb"
	"google.golang.org/api/iterator"
)

// showEffectiveFlowLogsConfigs displays the effective VPC Flow Logs configurations for a network.
func showEffectiveFlowLogsConfigs(ctx context.Context, w io.Writer, projectID string, networkID string) error {
	resource := fmt.Sprintf("projects/%s/global/networks/%s", projectID, networkID)
	parent := fmt.Sprintf("projects/%s/locations/global", projectID)

	client, err := networkmanagement.NewVpcFlowLogsClient(ctx)
	if err != nil {
		return fmt.Errorf("creating VPC Flow Logs client: %w", err)
	}
	defer client.Close()

	req := &networkmanagementpb.ShowEffectiveFlowLogsConfigsRequest{
		Parent:   parent,
		Resource: resource,
	}

	it := client.ShowEffectiveFlowLogsConfigs(ctx, req)
	var count int
	for {
		config, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("showing effective flow logs configs for network %q in project %q: %w", networkID, projectID, err)
		}
		count++
		fmt.Fprintf(w, "Effective flow logs config: %s\n", config.GetName())
	}

	if count == 0 {
		fmt.Fprintf(w, "No effective flow logs configs found for network %s\n", networkID)
	}

	return nil
}

// [END networkmanagement_v1_vpcflowlogsservice_show_effective_flow_logs_configs]