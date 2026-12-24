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

// [START discoveryengine_v1_conversationalsearchservice_session_create]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
)

// createSession creates a new conversational search session in a data store.
func createSession(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s", projectID, locationID, dataStoreID)
	session := &discoveryenginepb.Session{
		DisplayName: "example-session",
	}

	client, err := discoveryengine.NewConversationalSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("NewConversationalSearchClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateSessionRequest{
		Parent:  parent,
		Session: session,
	}

	resp, err := client.CreateSession(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateSession failed (project=%s, location=%s, dataStore=%s): %w", projectID, locationID, dataStoreID, err)
	}

	fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
	fmt.Fprintf(w, "Name: %s\n", resp.GetName())
	fmt.Fprintf(w, "State: %s\n", resp.GetState().String())
	return nil
}

// [END discoveryengine_v1_conversationalsearchservice_session_create]