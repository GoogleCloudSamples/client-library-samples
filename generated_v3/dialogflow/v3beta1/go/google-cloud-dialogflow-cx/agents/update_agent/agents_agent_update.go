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

// [START dialogflow_v3beta1_agents_agent_update]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateAgent updates the description of an existing Dialogflow CX agent.
func updateAgent(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	agent := &cxpb.Agent{
		Name:        fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID),
		Description: "Updated agent description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewAgentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating agents client: %w", err)
	}
	defer client.Close()

	req := &cxpb.UpdateAgentRequest{
		Agent:      agent,
		UpdateMask: updateMask,
	}

	res, err := client.UpdateAgent(ctx, req)
	if err != nil {
		return fmt.Errorf("updating agent %q in location %q and project %q: %w", agentID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated agent: %s\n", res.GetName())
	return nil
}

// [END dialogflow_v3beta1_agents_agent_update]