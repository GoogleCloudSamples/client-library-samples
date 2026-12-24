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

// [START dialogflow_v3beta1_agents_restore_agent]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// Use the RestoreAgent method.
func restoreAgent(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, agentURI string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewAgentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewAgentsClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.RestoreAgentRequest{
		Name: name,
		Agent: &cxpb.RestoreAgentRequest_AgentUri{
			AgentUri: agentURI,
		},
	}

	// RestoreAgent initiates a long-running operation to restore agent resources.
	op, err := client.RestoreAgent(ctx, req)
	if err != nil {
		return fmt.Errorf("RestoreAgent failed: %w", err)
	}

	// Wait blocks until the restore operation finishes.
	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for RestoreAgent operation failed: %w", err)
	}

	fmt.Fprintf(w, "Agent %s restored successfully\n", name)

	return nil
}

// [END dialogflow_v3beta1_agents_restore_agent]