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

// [START dialogflow_v3_playbooks_playbook_update]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	"cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updatePlaybook updates the display name of a Dialogflow CX playbook.
func updatePlaybook(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, playbookID string) error {
	endpoint := fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)
	client, err := cx.NewPlaybooksClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("creating PlaybooksClient: %w", err)
	}
	defer client.Close()

	playbook := &cxpb.Playbook{
		Name:        fmt.Sprintf("projects/%s/locations/%s/agents/%s/playbooks/%s", projectID, locationID, agentID, playbookID),
		DisplayName: "updated playbook",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	req := &cxpb.UpdatePlaybookRequest{
		Playbook:   playbook,
		UpdateMask: updateMask,
	}

	response, err := client.UpdatePlaybook(ctx, req)
	if err != nil {
		return fmt.Errorf("updating playbook %q in project %q, location %q, agent %q: %w", playbookID, projectID, locationID, agentID, err)
	}

	fmt.Fprintf(w, "Updated playbook: %s\n", response.GetName())

	return nil
}

// [END dialogflow_v3_playbooks_playbook_update]