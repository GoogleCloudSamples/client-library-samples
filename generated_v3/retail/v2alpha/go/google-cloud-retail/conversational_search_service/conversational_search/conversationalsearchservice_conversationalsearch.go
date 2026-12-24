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

// [START retail_v2alpha_conversationalsearchservice_conversational_search]

import (
	"context"
	"errors"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// conversationalSearch executes a conversational search query against the Retail service.
func conversationalSearch(ctx context.Context, w io.Writer, projectID string, visitorID string, locationID string) error {
	placement := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/placements/default_search", projectID, locationID)
	branch := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/branches/0", projectID, locationID)
	query := "shoes"

	client, err := retail.NewConversationalSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("creating conversational search client: %w", err)
	}
	defer client.Close()

	req := &retailpb.ConversationalSearchRequest{
		Placement: placement,
		Branch:    branch,
		Query:     query,
		VisitorId: visitorID,
	}

	stream, err := client.ConversationalSearch(ctx, req)
	if err != nil {
		return fmt.Errorf("starting conversational search for placement %q in project %q and location %q: %w", placement, projectID, locationID, err)
	}

	for {
		resp, err := stream.Recv()
		if errors.Is(err, io.EOF) {
			break
		}
		if err != nil {
			return fmt.Errorf("receiving conversational search response for placement %q in project %q and location %q: %w", placement, projectID, locationID, err)
		}

		fmt.Fprintf(w, "Conversation ID: %s\n", resp.GetConversationId())
	}

	return nil
}

// [END retail_v2alpha_conversationalsearchservice_conversational_search]