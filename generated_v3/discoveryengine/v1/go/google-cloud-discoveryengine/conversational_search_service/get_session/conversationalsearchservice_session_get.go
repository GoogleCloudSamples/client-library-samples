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

// [START discoveryengine_v1_conversationalsearchservice_session_get]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
)

// getSession retrieves an existing conversational session.
func getSession(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, sessionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/collections/default_collection/dataStores/%s/sessions/%s", projectID, locationID, dataStoreID, sessionID)

	client, err := discoveryengine.NewConversationalSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("NewConversationalSearchClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.GetSessionRequest{
		Name: name,
	}

	session, err := client.GetSession(ctx, req)
	if err != nil {
		return fmt.Errorf("GetSession: %w", err)
	}

	fmt.Fprintf(w, "Session name: %s\n", session.GetName())
	fmt.Fprintf(w, "Session state: %v\n", session.GetState())

	return nil
}

// [END discoveryengine_v1_conversationalsearchservice_session_get]