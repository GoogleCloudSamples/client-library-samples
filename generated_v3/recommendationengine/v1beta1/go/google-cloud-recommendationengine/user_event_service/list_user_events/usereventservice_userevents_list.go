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

// [START recommendationengine_v1beta1_usereventservice_userevents_list]

import (
	"context"
	"fmt"
	"io"

	recommendationengine "cloud.google.com/go/recommendationengine/apiv1beta1"
	"cloud.google.com/go/recommendationengine/apiv1beta1/recommendationenginepb"
	"google.golang.org/api/iterator"
)

// listUserEvents retrieves user events from the default event store.
func listUserEvents(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/eventStores/default_event_store", projectID, locationID)

	client, err := recommendationengine.NewUserEventClient(ctx)
	if err != nil {
		return fmt.Errorf("creating UserEventClient: %w", err)
	}
	defer client.Close()

	req := &recommendationenginepb.ListUserEventsRequest{
		Parent: parent,
	}

	it := client.ListUserEvents(ctx, req)
	for {
		event, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing user events for parent %q in project %q: %w", parent, projectID, err)
		}

		fmt.Fprintf(w, "User event type: %s\n", event.GetEventType())
	}

	return nil
}

// [END recommendationengine_v1beta1_usereventservice_userevents_list]