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

// [START livestream_v1_livestreamservice_clips_list]

import (
	"context"
	"fmt"
	"io"

	livestream "cloud.google.com/go/video/livestream/apiv1"
	livestreampb "cloud.google.com/go/video/livestream/apiv1/livestreampb"
	"google.golang.org/api/iterator"
)

// listClips retrieves all clips associated with a given channel.
func listClips(ctx context.Context, w io.Writer, projectID string, locationID string, channelID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/channels/%s", projectID, locationID, channelID)

	client, err := livestream.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &livestreampb.ListClipsRequest{
		Parent: parent,
	}

	it := client.ListClips(ctx, req)
	count := 0
	for {
		clip, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListClips: %w", err)
		}
		count++
		fmt.Fprintf(w, "Clip: %s (State: %s)\n", clip.GetName(), clip.GetState())
	}
	fmt.Fprintf(w, "Listed %d clip(s) for channel %s.\n", count, channelID)

	return nil
}

// [END livestream_v1_livestreamservice_clips_list]
