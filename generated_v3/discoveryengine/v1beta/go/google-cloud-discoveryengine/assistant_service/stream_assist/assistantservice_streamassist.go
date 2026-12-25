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

// [START discoveryengine_v1beta_assistantservice_stream_assist]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
)

// streamAssist queries an assistant using a streaming connection.
func streamAssist(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, engineID string, assistantID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/collections/%s/engines/%s/assistants/%s", projectID, locationID, collectionID, engineID, assistantID)
	query := &discoveryenginepb.Query{
		Content: &discoveryenginepb.Query_Text{
			Text: "What is Vertex AI Search?",
		},
	}

	client, err := discoveryengine.NewAssistantClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAssistantClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.StreamAssistRequest{
		Name:  name,
		Query: query,
	}

	stream, err := client.StreamAssist(ctx, req)
	if err != nil {
		return fmt.Errorf("StreamAssist failed: %w", err)
	}

	for {
		resp, err := stream.Recv()
		if err == io.EOF {
			break
		}
		if err != nil {
			return fmt.Errorf("stream.Recv failed: %w", err)
		}
		fmt.Fprintf(w, "Received stream response: %v\n", resp)
	}

	return nil
}

// [END discoveryengine_v1beta_assistantservice_stream_assist]