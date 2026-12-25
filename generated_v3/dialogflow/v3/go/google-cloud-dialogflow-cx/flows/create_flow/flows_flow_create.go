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

// [START dialogflow_v3_flows_flow_create]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// createFlow creates a flow in a Dialogflow CX agent.
func createFlow(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)
	flow := &cxpb.Flow{
		DisplayName: "example-flow",
		Description: "An example flow created with the Dialogflow CX API.",
	}

	var clientOptions []option.ClientOption
	if locationID != "global" {
		clientOptions = append(clientOptions, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewFlowsClient(ctx, clientOptions...)
	if err != nil {
		return fmt.Errorf("NewFlowsClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.CreateFlowRequest{
		Parent: parent,
		Flow:   flow,
	}

	res, err := client.CreateFlow(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateFlow failed: %w", err)
	}

	fmt.Fprintf(w, "Created flow: %s\n", res.GetName())
	return nil
}

// [END dialogflow_v3_flows_flow_create]