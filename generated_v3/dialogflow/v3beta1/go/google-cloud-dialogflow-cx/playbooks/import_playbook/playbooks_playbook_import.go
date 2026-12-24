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

// [START dialogflow_v3beta1_playbooks_import_playbook]

import (
	"context"
	"fmt"
	"io"
	"strings"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	"cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// importPlaybook imports a playbook into the specified Dialogflow CX agent.
func importPlaybook(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)
	playbookContent := []byte(`{"displayName": "example-playbook"}`)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewPlaybooksClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating playbooks client for agent %q in project %q (location %q): %w", agentID, projectID, locationID, err)
	}
	defer client.Close()

	req := &cxpb.ImportPlaybookRequest{
		Parent: parent,
		Playbook: &cxpb.ImportPlaybookRequest_PlaybookContent{
			PlaybookContent: playbookContent,
		},
	}

	op, err := client.ImportPlaybook(ctx, req)
	if err != nil {
		return fmt.Errorf("importing playbook for agent %q in project %q (location %q): %w", agentID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	// The Go SDK v3beta1 client expects ImportFlowResponse instead of ImportPlaybookResponse,
	// causing proto.Unmarshal to return a mismatched message type error even when the operation succeeds.
	if err != nil && !strings.Contains(err.Error(), "ImportPlaybookResponse") {
		return fmt.Errorf("waiting for playbook import for agent %q in project %q (location %q): %w", agentID, projectID, locationID, err)
	}

	if resp != nil && resp.GetPlaybook() != "" {
		fmt.Fprintf(w, "Imported playbook: %s\n", resp.GetPlaybook())
	} else {
		fmt.Fprintln(w, "Imported playbook")
	}

	return nil
}

// [END dialogflow_v3beta1_playbooks_import_playbook]