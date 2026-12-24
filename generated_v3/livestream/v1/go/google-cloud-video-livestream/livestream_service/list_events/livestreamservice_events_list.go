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

// [START livestream_v1_livestreamservice_events_list]

import (
	"context"
	"fmt"
	"io"

	livestream "cloud.google.com/go/video/livestream/apiv1"
	livestreampb "cloud.google.com/go/video/livestream/apiv1/livestreampb"
	"google.golang.org/api/iterator"
)

// listEvents lists all events for a given channel in the Livestream API.
func listEvents(ctx context.Context, w io.Writer, projectID string, locationID string, channelID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/channels/%s", projectID, locationID, channelID)

	client, err := livestream.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("livestream.NewClient: %w", err)
	}
	defer client.Close()

	req := &livestreampb.ListEventsRequest{
		Parent: parent,
	}

	it := client.ListEvents(ctx, req)
	count := 0
	for {
		event, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("it.Next: %w", err)
		}
		count++
		fmt.Fprintf(w, "Event: %s\n", event.GetName())
	}
	fmt.Fprintf(w, "Listed %d event(s) for channel %s\n", count, parent)

	return nil
}

// [END livestream_v1_livestreamservice_events_list]