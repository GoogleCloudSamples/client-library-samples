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

// [START discoveryengine_v1beta_conversationalsearchservice_session_create]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	"cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
)

// createSession creates a conversational search session in a data store.
func createSession(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, sessionID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s", projectID, locationID, dataStoreID)

	session := &discoveryenginepb.Session{
		DisplayName:  "Example Session",
		UserPseudoId: "example-user-pseudo-id",
	}

	client, err := discoveryengine.NewConversationalSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("NewConversationalSearchClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateSessionRequest{
		Parent:    parent,
		Session:   session,
		SessionId: sessionID,
	}

	resp, err := client.CreateSession(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateSession failed: %w", err)
	}

	fmt.Fprintf(w, "Created session: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1beta_conversationalsearchservice_session_create]