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

// [START dialogflow_v3_playbooks_playbookversion_create]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// createPlaybookVersion creates a version snapshot for a Dialogflow CX playbook.
func createPlaybookVersion(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, playbookID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s/playbooks/%s", projectID, locationID, agentID, playbookID)
	playbookVersion := &cxpb.PlaybookVersion{
		Description: "Production release version",
	}

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewPlaybooksClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewPlaybooksClient failed (project_id=%s, location_id=%s): %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &cxpb.CreatePlaybookVersionRequest{
		Parent:          parent,
		PlaybookVersion: playbookVersion,
	}

	resp, err := client.CreatePlaybookVersion(ctx, req)
	if err != nil {
		return fmt.Errorf("CreatePlaybookVersion failed (project_id=%s, location_id=%s, agent_id=%s, playbook_id=%s): %w", projectID, locationID, agentID, playbookID, err)
	}

	fmt.Fprintf(w, "Description: %s\n", resp.GetDescription())
	fmt.Fprintf(w, "Name: %s\n", resp.GetName())
	if resp.GetUpdateTime() != nil {
		fmt.Fprintf(w, "Update Time: %s\n", resp.GetUpdateTime().AsTime().Format("2006-01-02T15:04:05Z07:00"))
	}
	return nil
}

// [END dialogflow_v3_playbooks_playbookversion_create]
