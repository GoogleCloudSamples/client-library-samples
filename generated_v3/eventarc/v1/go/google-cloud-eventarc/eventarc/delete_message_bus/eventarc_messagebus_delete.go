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

// [START eventarc_v1_eventarc_messagebus_delete]

import (
	"context"
	"fmt"
	"io"

	eventarc "cloud.google.com/go/eventarc/apiv1"
	"cloud.google.com/go/eventarc/apiv1/eventarcpb"
)

// deleteMessageBus deletes an existing Eventarc message bus.
func deleteMessageBus(ctx context.Context, w io.Writer, projectID string, locationID string, messageBusID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/messageBuses/%s", projectID, locationID, messageBusID)

	client, err := eventarc.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating eventarc client: %w", err)
	}
	defer client.Close()

	req := &eventarcpb.DeleteMessageBusRequest{
		Name: name,
	}

	op, err := client.DeleteMessageBus(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting message bus %q in location %q project %q: %w", messageBusID, locationID, projectID, err)
	}

	if _, err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for message bus %q deletion in location %q project %q: %w", messageBusID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted message bus: %s\n", name)
	return nil
}

// [END eventarc_v1_eventarc_messagebus_delete]