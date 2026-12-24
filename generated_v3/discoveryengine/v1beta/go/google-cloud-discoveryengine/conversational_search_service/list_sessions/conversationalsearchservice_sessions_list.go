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

// [START discoveryengine_v1beta_conversationalsearchservice_sessions_list]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listSessions lists conversational search sessions in a Discovery Engine data store.
func listSessions(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/default_collection/dataStores/%s", projectID, locationID, dataStoreID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-discoveryengine.googleapis.com:443", locationID)))
	}

	client, err := discoveryengine.NewConversationalSearchClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewConversationalSearchClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListSessionsRequest{
		Parent: parent,
	}

	it := client.ListSessions(ctx, req)
	for {
		session, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate sessions: %w", err)
		}
		fmt.Fprintf(w, "Session: %s\n", session.GetName())
	}

	return nil
}

// [END discoveryengine_v1beta_conversationalsearchservice_sessions_list]