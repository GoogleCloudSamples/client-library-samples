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

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// [START dialogflow_v3_playbooks_playbooks_list]

// listPlaybooks lists the playbooks for a specified Dialogflow CX agent.
func listPlaybooks(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)

	var clientOpts []option.ClientOption
	if locationID != "global" {
		clientOpts = append(clientOpts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewPlaybooksClient(ctx, clientOpts...)
	if err != nil {
		return fmt.Errorf("creating playbooks client for agent %q in location %q in project %q: %w", agentID, locationID, projectID, err)
	}
	defer client.Close()

	req := &cxpb.ListPlaybooksRequest{
		Parent: parent,
	}

	it := client.ListPlaybooks(ctx, req)
	for {
		playbook, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing playbooks for agent %q in location %q in project %q: %w", agentID, locationID, projectID, err)
		}

		fmt.Fprintf(w, "Playbook: %s (Display Name: %s)\n", playbook.GetName(), playbook.GetDisplayName())
	}

	return nil
}

// [END dialogflow_v3_playbooks_playbooks_list]