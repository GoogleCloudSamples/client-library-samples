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

// [START livestream_v1_livestreamservice_start_channel]

import (
	"context"
	"fmt"
	"io"

	livestream "cloud.google.com/go/video/livestream/apiv1"
	livestreampb "cloud.google.com/go/video/livestream/apiv1/livestreampb"
)

// startChannel starts an existing stopped livestream channel.
func startChannel(ctx context.Context, w io.Writer, projectID string, locationID string, channelID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/channels/%s", projectID, locationID, channelID)

	client, err := livestream.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("livestream.NewClient: %w", err)
	}
	defer client.Close()

	req := &livestreampb.StartChannelRequest{
		Name: name,
	}

	op, err := client.StartChannel(ctx, req)
	if err != nil {
		return fmt.Errorf("client.StartChannel: %w", err)
	}

	if _, err := op.Wait(ctx); err != nil {
		return fmt.Errorf("op.Wait: %w", err)
	}

	fmt.Fprintf(w, "Started channel: %s\n", name)
	return nil
}

// [END livestream_v1_livestreamservice_start_channel]