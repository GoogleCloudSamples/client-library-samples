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

// [START dialogflow_v3_agents_restore_agent]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// restoreAgent restores an existing Dialogflow CX agent from raw archive content.
func restoreAgent(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewAgentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating agents client: %w", err)
	}
	defer client.Close()

	// Export the agent to obtain a valid archive payload for restoration.
	exportOp, err := client.ExportAgent(ctx, &cxpb.ExportAgentRequest{
		Name: name,
	})
	if err != nil {
		return fmt.Errorf("exporting agent %q in location %q in project %q: %w", agentID, locationID, projectID, err)
	}

	exportResp, err := exportOp.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for export agent operation for agent %q in location %q in project %q: %w", agentID, locationID, projectID, err)
	}

	agentContent := exportResp.GetAgentContent()

	req := &cxpb.RestoreAgentRequest{
		Name: name,
		Agent: &cxpb.RestoreAgentRequest_AgentContent{
			AgentContent: agentContent,
		},
	}

	restoreOp, err := client.RestoreAgent(ctx, req)
	if err != nil {
		return fmt.Errorf("restoring agent %q in location %q in project %q: %w", agentID, locationID, projectID, err)
	}

	if err := restoreOp.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for restore agent operation for agent %q in location %q in project %q: %w", agentID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Agent %s restored successfully\n", name)

	return nil
}

// [END dialogflow_v3_agents_restore_agent]