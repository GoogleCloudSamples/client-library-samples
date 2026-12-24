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

// [START dialogflow_v3beta1_examples_example_create]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// createExample creates a playbook example in Dialogflow CX.
func createExample(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, playbookID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s/playbooks/%s", projectID, locationID, agentID, playbookID)

	userAction := &cxpb.Action{
		Action: &cxpb.Action_UserUtterance{
			UserUtterance: &cxpb.UserUtterance{
				Text: "Hello",
			},
		},
	}
	agentAction := &cxpb.Action{
		Action: &cxpb.Action_AgentUtterance{
			AgentUtterance: &cxpb.AgentUtterance{
				Text: "How can I assist you?",
			},
		},
	}

	example := &cxpb.Example{
		DisplayName:       "example-display-name",
		ConversationState: cxpb.OutputState_OUTPUT_STATE_OK,
		Actions: []*cxpb.Action{
			userAction,
			agentAction,
		},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewExamplesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewExamplesClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.CreateExampleRequest{
		Parent:  parent,
		Example: example,
	}

	resp, err := client.CreateExample(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateExample failed: %w", err)
	}

	fmt.Fprintf(w, "Created example: %s\n", resp.GetName())
	return nil
}

// [END dialogflow_v3beta1_examples_example_create]