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

// [START eventarc_v1_eventarc_messagebus_create]

import (
	"context"
	"fmt"
	"io"

	eventarc "cloud.google.com/go/eventarc/apiv1"
	"cloud.google.com/go/eventarc/apiv1/eventarcpb"
)

// createMessageBus creates a new Eventarc message bus in the specified project and location.
func createMessageBus(ctx context.Context, w io.Writer, messageBusID string, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	messageBus := &eventarcpb.MessageBus{
		LoggingConfig: &eventarcpb.LoggingConfig{
			LogSeverity: eventarcpb.LoggingConfig_INFO,
		},
	}

	client, err := eventarc.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating eventarc client: %w", err)
	}
	defer client.Close()

	req := &eventarcpb.CreateMessageBusRequest{
		Parent:       parent,
		MessageBus:   messageBus,
		MessageBusId: messageBusID,
	}

	op, err := client.CreateMessageBus(ctx, req)
	if err != nil {
		return fmt.Errorf("creating message bus %q in location %q project %q: %w", messageBusID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for message bus %q creation in location %q project %q: %w", messageBusID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created message bus: %s\n", resp.GetName())
	return nil
}

// [END eventarc_v1_eventarc_messagebus_create]