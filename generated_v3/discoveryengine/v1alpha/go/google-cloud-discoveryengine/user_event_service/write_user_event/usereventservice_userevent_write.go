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

// [START discoveryengine_v1alpha_usereventservice_write_user_event]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// writeUserEvent writes a user event to the specified data store.
func writeUserEvent(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataStores/%s", projectID, locationID, collectionID, dataStoreID)
	userEvent := &discoveryenginepb.UserEvent{
		EventType:    "view-home-page",
		UserPseudoId: "visitor-001",
	}

	client, err := discoveryengine.NewUserEventClient(ctx)
	if err != nil {
		return fmt.Errorf("NewUserEventClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.WriteUserEventRequest{
		Parent:    parent,
		UserEvent: userEvent,
	}

	resp, err := client.WriteUserEvent(ctx, req)
	if err != nil {
		return fmt.Errorf("WriteUserEvent failed: %w", err)
	}

	fmt.Fprintf(w, "Event Type: %s\nUser Pseudo ID: %s\n", resp.GetEventType(), resp.GetUserPseudoId())
	return nil
}

// [END discoveryengine_v1alpha_usereventservice_write_user_event]