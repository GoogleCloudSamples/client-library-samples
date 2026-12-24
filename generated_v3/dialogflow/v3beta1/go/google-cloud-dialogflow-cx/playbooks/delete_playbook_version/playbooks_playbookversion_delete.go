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

// [START dialogflow_v3beta1_playbooks_playbookversion_delete]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// deletePlaybookVersion deletes a specified version of a Dialogflow CX playbook.
func deletePlaybookVersion(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, playbookID string, versionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/playbooks/%s/versions/%s", projectID, locationID, agentID, playbookID, versionID)

	apiEndpoint := fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)
	client, err := cx.NewPlaybooksClient(ctx, option.WithEndpoint(apiEndpoint))
	if err != nil {
		return fmt.Errorf("creating playbooks client for project %q, location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &cxpb.DeletePlaybookVersionRequest{
		Name: name,
	}

	if err := client.DeletePlaybookVersion(ctx, req); err != nil {
		return fmt.Errorf("deleting playbook version %q in playbook %q, agent %q, project %q, location %q: %w", versionID, playbookID, agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted playbook version: %s\n", name)
	return nil
}

// [END dialogflow_v3beta1_playbooks_playbookversion_delete]