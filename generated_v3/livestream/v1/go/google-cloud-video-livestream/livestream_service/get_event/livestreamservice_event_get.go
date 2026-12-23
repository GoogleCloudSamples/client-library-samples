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

// [START livestream_v1_livestreamservice_event_get]

import (
	"context"
	"fmt"
	"io"

	livestream "cloud.google.com/go/video/livestream/apiv1"
	livestreampb "cloud.google.com/go/video/livestream/apiv1/livestreampb"
)

// getEvent retrieves the specified event resource from a channel.
func getEvent(ctx context.Context, w io.Writer, projectID string, locationID string, channelID string, eventID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/channels/%s/events/%s", projectID, locationID, channelID, eventID)

	client, err := livestream.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("livestream.NewClient: %w", err)
	}
	defer client.Close()

	req := &livestreampb.GetEventRequest{
		Name: name,
	}

	response, err := client.GetEvent(ctx, req)
	if err != nil {
		return fmt.Errorf("client.GetEvent: %w", err)
	}

	fmt.Fprintf(w, "Retrieved event: %s\n", response.GetName())
	fmt.Fprintf(w, "State: %v\n", response.GetState())

	return nil
}

// [END livestream_v1_livestreamservice_event_get]