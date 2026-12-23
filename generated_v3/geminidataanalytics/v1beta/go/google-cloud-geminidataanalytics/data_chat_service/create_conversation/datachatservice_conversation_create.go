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

// [START geminidataanalytics_v1beta_datachatservice_conversation_create]

import (
	"context"
	"fmt"
	"io"

	geminidataanalytics "cloud.google.com/go/geminidataanalytics/apiv1beta"
	geminidataanalyticspb "cloud.google.com/go/geminidataanalytics/apiv1beta/geminidataanalyticspb"
)

// createConversation creates a conversation in Gemini Data Analytics DataChatService.
func createConversation(ctx context.Context, w io.Writer, projectID string, locationID string, conversationID string, dataAgentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	conversation := &geminidataanalyticspb.Conversation{
		Agents: []string{
			fmt.Sprintf("projects/%s/locations/%s/dataAgents/%s", projectID, locationID, dataAgentID),
		},
		Title: "Sales Q&A",
	}

	client, err := geminidataanalytics.NewDataChatClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataChatClient: %w", err)
	}
	defer client.Close()

	req := &geminidataanalyticspb.CreateConversationRequest{
		Parent:         parent,
		ConversationId: conversationID,
		Conversation:   conversation,
	}

	resp, err := client.CreateConversation(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateConversation: %w", err)
	}

	fmt.Fprintf(w, "Created conversation: %s\n", resp.GetName())
	fmt.Fprintf(w, "Agents: %v\n", resp.GetAgents())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", resp.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "Title: %s\n", resp.GetTitle())
	return nil
}

// [END geminidataanalytics_v1beta_datachatservice_conversation_create]