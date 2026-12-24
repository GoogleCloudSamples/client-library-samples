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

// [START dialogflow_v3beta1_intents_intent_delete]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// deleteIntent deletes a specified intent from a Dialogflow CX agent.
func deleteIntent(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, intentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/intents/%s", projectID, locationID, agentID, intentID)

	var clientOptions []option.ClientOption
	if locationID != "global" {
		clientOptions = append(clientOptions, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewIntentsClient(ctx, clientOptions...)
	if err != nil {
		return fmt.Errorf("creating intents client: %w", err)
	}
	defer client.Close()

	req := &cxpb.DeleteIntentRequest{
		Name: name,
	}

	if err := client.DeleteIntent(ctx, req); err != nil {
		return fmt.Errorf("deleting intent %q in project %q, location %q, agent %q: %w", intentID, projectID, locationID, agentID, err)
	}

	fmt.Fprintf(w, "Deleted intent: %s\n", name)

	return nil
}

// [END dialogflow_v3beta1_intents_intent_delete]