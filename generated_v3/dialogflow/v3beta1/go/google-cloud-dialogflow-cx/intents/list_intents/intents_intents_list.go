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

// [START dialogflow_v3beta1_intents_intents_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listIntents lists all intents in the specified agent.
func listIntents(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewIntentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating intents client: %w", err)
	}
	defer client.Close()

	req := &cxpb.ListIntentsRequest{
		Parent: parent,
	}

	it := client.ListIntents(ctx, req)
	for {
		intent, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing intents for agent %q in location %q and project %q: %w", agentID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Intent: %s (display name: %s)\n", intent.GetName(), intent.GetDisplayName())
	}

	return nil
}

// [END dialogflow_v3beta1_intents_intents_list]