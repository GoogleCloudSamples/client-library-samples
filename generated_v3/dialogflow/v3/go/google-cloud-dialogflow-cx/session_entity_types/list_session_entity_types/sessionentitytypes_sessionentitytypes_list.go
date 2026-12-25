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

// [START dialogflow_v3_sessionentitytypes_sessionentitytypes_list]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listSessionEntityTypes lists the session entity types in the specified Dialogflow CX session.
func listSessionEntityTypes(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, sessionID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s/sessions/%s", projectID, locationID, agentID, sessionID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewSessionEntityTypesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating session entity types client for project %q (location %q): %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &cxpb.ListSessionEntityTypesRequest{
		Parent: parent,
	}

	it := client.ListSessionEntityTypes(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing session entity types for session %q in agent %q (project %q, location %q): %w", sessionID, agentID, projectID, locationID, err)
		}

		fmt.Fprintf(w, "Session entity type: %s\n", resp.GetName())
	}

	return nil
}

// [END dialogflow_v3_sessionentitytypes_sessionentitytypes_list]