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

// [START discoveryengine_v1beta_conversationalsearchservice_session_delete]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/api/option"
)

// deleteSession deletes a conversational search session from a data store.
func deleteSession(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, sessionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/sessions/%s", projectID, locationID, dataStoreID, sessionID)

	var clientOpts []option.ClientOption
	if locationID != "" && locationID != "global" {
		clientOpts = append(clientOpts, option.WithEndpoint(fmt.Sprintf("%s-discoveryengine.googleapis.com:443", locationID)))
	}

	client, err := discoveryengine.NewConversationalSearchClient(ctx, clientOpts...)
	if err != nil {
		return fmt.Errorf("NewConversationalSearchClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.DeleteSessionRequest{
		Name: name,
	}

	if err := client.DeleteSession(ctx, req); err != nil {
		return fmt.Errorf("DeleteSession: %w", err)
	}

	fmt.Fprintf(w, "Deleted session: %s\n", name)
	return nil
}

// [END discoveryengine_v1beta_conversationalsearchservice_session_delete]