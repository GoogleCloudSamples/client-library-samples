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

// [START discoveryengine_v1alpha_conversationalsearchservice_conversation_delete]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// deleteConversation deletes an existing conversation in a DataStore.
func deleteConversation(ctx context.Context, w io.Writer, locationID string, dataStoreID string, conversationID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/conversations/%s", projectID, locationID, dataStoreID, conversationID)

	client, err := discoveryengine.NewConversationalSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("NewConversationalSearchClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.DeleteConversationRequest{
		Name: name,
	}

	if err := client.DeleteConversation(ctx, req); err != nil {
		return fmt.Errorf("DeleteConversation: %w", err)
	}

	fmt.Fprintf(w, "Deleted conversation: %s\n", name)

	return nil
}

// [END discoveryengine_v1alpha_conversationalsearchservice_conversation_delete]
