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

// [START livestream_v1_livestreamservice_channel_update]

import (
	"context"
	"fmt"
	"io"
	"time"

	livestream "cloud.google.com/go/video/livestream/apiv1"
	livestreampb "cloud.google.com/go/video/livestream/apiv1/livestreampb"
	fieldmaskpb "google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateChannel updates the logging configuration of a Live Stream channel.
func updateChannel(ctx context.Context, w io.Writer, projectID string, locationID string, channelID string) error {
	channel := &livestreampb.Channel{
		Name: fmt.Sprintf("projects/%s/locations/%s/channels/%s", projectID, locationID, channelID),
		LogConfig: &livestreampb.LogConfig{
			LogSeverity: livestreampb.LogConfig_DEBUG,
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"log_config"},
	}

	client, err := livestream.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	req := &livestreampb.UpdateChannelRequest{
		Channel:    channel,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateChannel(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateChannel: %w", err)
	}

	response, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Updated channel: %s\n", response.GetName())
	if response.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", response.GetCreateTime().AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Log Severity: %s\n", response.GetLogConfig().GetLogSeverity())
	return nil
}

// [END livestream_v1_livestreamservice_channel_update]
