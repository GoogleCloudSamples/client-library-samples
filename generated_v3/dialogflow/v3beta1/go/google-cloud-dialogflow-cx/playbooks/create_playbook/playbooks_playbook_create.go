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

// [START dialogflow_v3beta1_playbooks_playbook_create]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// createPlaybook creates a new playbook in a Dialogflow CX agent.
func createPlaybook(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)
	playbook := &cxpb.Playbook{
		DisplayName: "example-playbook",
		Goal:        "Assist users with troubleshooting common account issues",
	}

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewPlaybooksClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewPlaybooksClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.CreatePlaybookRequest{
		Parent:   parent,
		Playbook: playbook,
	}

	resp, err := client.CreatePlaybook(ctx, req)
	if err != nil {
		return fmt.Errorf("CreatePlaybook failed: %w", err)
	}

	fmt.Fprintf(w, "Created playbook: %s\n", resp.GetName())
	return nil
}

// [END dialogflow_v3beta1_playbooks_playbook_create]