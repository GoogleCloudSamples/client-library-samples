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

// [START geminidataanalytics_v1_datachatservice_conversation_delete]

import (
	"context"
	"fmt"
	"io"

	geminidataanalytics "cloud.google.com/go/geminidataanalytics/apiv1"
	geminidataanalyticspb "cloud.google.com/go/geminidataanalytics/apiv1/geminidataanalyticspb"
)

// deleteConversation deletes an existing conversation in Gemini Data Analytics.
func deleteConversation(ctx context.Context, w io.Writer, projectID string, locationID string, conversationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/conversations/%s", projectID, locationID, conversationID)

	client, err := geminidataanalytics.NewDataChatClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataChatClient failed: %w", err)
	}
	defer client.Close()

	req := &geminidataanalyticspb.DeleteConversationRequest{
		Name: name,
	}

	if err := client.DeleteConversation(ctx, req); err != nil {
		return fmt.Errorf("DeleteConversation failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted conversation: %s\n", name)
	return nil
}

// [END geminidataanalytics_v1_datachatservice_conversation_delete]
