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

// [START discoveryengine_v1alpha_conversationalsearchservice_conversations_list]

import (
	"context"
	"fmt"
	"io"
	"time"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
	"google.golang.org/api/iterator"
)

// listConversations lists all conversations for a Discovery Engine data store.
func listConversations(ctx context.Context, w io.Writer, locationID string, dataStoreID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s", projectID, locationID, dataStoreID)

	client, err := discoveryengine.NewConversationalSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("NewConversationalSearchClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListConversationsRequest{
		Parent: parent,
	}

	it := client.ListConversations(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate conversations for %s: %w", parent, err)
		}
		fmt.Fprintf(w, "Conversation: %s\n", resp.GetName())
		if startTime := resp.GetStartTime(); startTime != nil {
			fmt.Fprintf(w, "  Start Time: %s\n", startTime.AsTime().Format(time.RFC3339))
		}
		fmt.Fprintf(w, "  State: %s\n", resp.GetState())
	}

	return nil
}

// [END discoveryengine_v1alpha_conversationalsearchservice_conversations_list]