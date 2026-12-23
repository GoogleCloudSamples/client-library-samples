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

// [START dialogflow_v3beta1_agents_export_agent]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// exportAgent exports the specified Dialogflow CX agent.
func exportAgent(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewAgentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating AgentsClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.ExportAgentRequest{
		Name: name,
	}

	op, err := client.ExportAgent(ctx, req)
	if err != nil {
		return fmt.Errorf("exporting agent %q in project %q and location %q: %w", agentID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for export agent %q in project %q and location %q: %w", agentID, projectID, locationID, err)
	}

	if uri := resp.GetAgentUri(); uri != "" {
		fmt.Fprintf(w, "Exported agent %s to %s\n", agentID, uri)
	} else {
		fmt.Fprintf(w, "Exported agent %s successfully (%d bytes)\n", agentID, len(resp.GetAgentContent()))
	}

	return nil
}

// [END dialogflow_v3beta1_agents_export_agent]