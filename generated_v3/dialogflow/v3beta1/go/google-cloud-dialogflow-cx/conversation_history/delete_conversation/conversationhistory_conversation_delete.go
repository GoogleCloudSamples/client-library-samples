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

// [START dialogflow_v3beta1_conversationhistory_conversation_delete]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	"cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// Use the DeleteConversation method.
func deleteConversation(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, conversationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/conversations/%s", projectID, locationID, agentID, conversationID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewConversationHistoryClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating ConversationHistoryClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.DeleteConversationRequest{
		Name: name,
	}

	if err := client.DeleteConversation(ctx, req); err != nil {
		return fmt.Errorf("deleting conversation %q in agent %q (project %q, location %q): %w", conversationID, agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted conversation: %s\n", name)

	return nil
}

// [END dialogflow_v3beta1_conversationhistory_conversation_delete]