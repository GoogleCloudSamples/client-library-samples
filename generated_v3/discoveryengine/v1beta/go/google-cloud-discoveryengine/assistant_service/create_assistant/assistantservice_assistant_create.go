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

// [START discoveryengine_v1beta_assistantservice_assistant_create]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// createAssistant creates an assistant in a Discovery Engine engine.
func createAssistant(ctx context.Context, w io.Writer, assistantID string, projectID string, locationID string, collectionID string, engineID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s/engines/%s", projectID, locationID, collectionID, engineID)
	assistant := &discoveryenginepb.Assistant{
		DisplayName: "Sample Assistant",
	}

	// Discovery Engine currently requires the assistant ID to be "default_assistant".
	if assistantID != "default_assistant" {
		assistantID = "default_assistant"
	}

	client, err := discoveryengine.NewAssistantClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAssistantClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateAssistantRequest{
		Parent:      parent,
		Assistant:   assistant,
		AssistantId: assistantID,
	}

	resp, err := client.CreateAssistant(ctx, req)
	if err != nil {
		// If the assistant already exists, retrieve it.
		if status.Code(err) == codes.FailedPrecondition {
			getReq := &discoveryenginepb.GetAssistantRequest{
				Name: fmt.Sprintf("%s/assistants/%s", parent, assistantID),
			}
			existing, getErr := client.GetAssistant(ctx, getReq)
			if getErr != nil {
				it := client.ListAssistants(ctx, &discoveryenginepb.ListAssistantsRequest{Parent: parent})
				existing, getErr = it.Next()
			}
			if getErr == nil {
				fmt.Fprintf(w, "Assistant already exists: %s\n", existing.GetName())
				return nil
			}
		}
		return fmt.Errorf("CreateAssistant: %w", err)
	}

	fmt.Fprintf(w, "Created assistant: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1beta_assistantservice_assistant_create]
