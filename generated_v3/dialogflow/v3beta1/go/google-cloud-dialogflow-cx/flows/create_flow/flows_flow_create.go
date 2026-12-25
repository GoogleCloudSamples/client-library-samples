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

// [START dialogflow_v3beta1_flows_flow_create]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// createFlow creates a flow in an existing Dialogflow CX agent.
func createFlow(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)
	flow := &cxpb.Flow{
		DisplayName: "example-flow",
		Description: "Example flow for handling user queries.",
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewFlowsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating FlowsClient for project %q (location: %q): %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &cxpb.CreateFlowRequest{
		Parent: parent,
		Flow:   flow,
	}

	response, err := client.CreateFlow(ctx, req)
	if err != nil {
		return fmt.Errorf("creating flow in agent %q (project: %q, location: %q): %w", agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created flow: %s\n", response.GetName())
	return nil
}

// [END dialogflow_v3beta1_flows_flow_create]