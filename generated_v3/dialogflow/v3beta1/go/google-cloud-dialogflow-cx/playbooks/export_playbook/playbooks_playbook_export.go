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

// [START dialogflow_v3beta1_playbooks_export_playbook]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// exportPlaybook exports a Dialogflow CX playbook and writes the result to w.
func exportPlaybook(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, playbookID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/playbooks/%s", projectID, locationID, agentID, playbookID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewPlaybooksClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewPlaybooksClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.ExportPlaybookRequest{
		Name: name,
	}

	op, err := client.ExportPlaybook(ctx, req)
	if err != nil {
		return fmt.Errorf("ExportPlaybook failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for ExportPlaybook operation failed: %w", err)
	}

	if uri := resp.GetPlaybookUri(); uri != "" {
		fmt.Fprintf(w, "Exported playbook URI: %s\n", uri)
	} else {
		fmt.Fprintf(w, "Exported playbook content size: %d bytes\n", len(resp.GetPlaybookContent()))
	}

	return nil
}

// [END dialogflow_v3beta1_playbooks_export_playbook]