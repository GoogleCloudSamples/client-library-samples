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

// [START dialogflow_v3beta1_conversationhistory_conversation_get]

import (
	"context"
	"fmt"
	"io"
	"time"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// getConversation retrieves a Dialogflow CX conversation by resource name.
func getConversation(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, conversationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/conversations/%s", projectID, locationID, agentID, conversationID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewConversationHistoryClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewConversationHistoryClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.GetConversationRequest{
		Name: name,
	}

	conversation, err := client.GetConversation(ctx, req)
	if err != nil {
		return fmt.Errorf("GetConversation failed: %w", err)
	}

	fmt.Fprintf(w, "Conversation Name: %s\n", conversation.GetName())
	if conversation.GetStartTime() != nil {
		fmt.Fprintf(w, "Start Time: %s\n", conversation.GetStartTime().AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Language Code: %s\n", conversation.GetLanguageCode())
	fmt.Fprintf(w, "Type: %s\n", conversation.GetType().String())
	return nil
}

// [END dialogflow_v3beta1_conversationhistory_conversation_get]
