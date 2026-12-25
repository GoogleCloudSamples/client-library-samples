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

// [START dialogflow_v3_agents_agentvalidationresult_get]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// getAgentValidationResult gets the validation result for a Dialogflow CX agent.
func getAgentValidationResult(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/validationResult", projectID, locationID, agentID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewAgentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating AgentsClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.GetAgentValidationResultRequest{
		Name: name,
	}

	res, err := client.GetAgentValidationResult(ctx, req)
	if err != nil {
		return fmt.Errorf("getting agent validation result for agent %q in project %q, location %q: %w", agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Validation result: %s\n", res.GetName())
	fmt.Fprintf(w, "Flow validation results count: %d\n", len(res.GetFlowValidationResults()))

	return nil
}

// [END dialogflow_v3_agents_agentvalidationresult_get]