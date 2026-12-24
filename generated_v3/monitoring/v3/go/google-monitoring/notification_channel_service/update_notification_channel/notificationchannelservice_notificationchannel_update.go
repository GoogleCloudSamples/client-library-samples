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

// [START monitoring_v2_notificationchannelservice_notificationchannel_update]

import (
	"context"
	"fmt"
	"io"

	monitoring "cloud.google.com/go/monitoring/apiv3/v2"
	"cloud.google.com/go/monitoring/apiv3/v2/monitoringpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateNotificationChannel updates the description of an existing notification channel.
func updateNotificationChannel(ctx context.Context, w io.Writer, projectID string, notificationChannelID string) error {
	notificationChannel := &monitoringpb.NotificationChannel{
		Name:        fmt.Sprintf("projects/%s/notificationChannels/%s", projectID, notificationChannelID),
		Description: "Updated channel description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := monitoring.NewNotificationChannelClient(ctx)
	if err != nil {
		return fmt.Errorf("creating notification channel client: %w", err)
	}
	defer client.Close()

	req := &monitoringpb.UpdateNotificationChannelRequest{
		NotificationChannel: notificationChannel,
		UpdateMask:          updateMask,
	}

	resp, err := client.UpdateNotificationChannel(ctx, req)
	if err != nil {
		return fmt.Errorf("updating notification channel %q in project %q: %w", notificationChannelID, projectID, err)
	}

	fmt.Fprintf(w, "Updated notification channel: %s\n", resp.GetName())

	return nil
}

// [END monitoring_v2_notificationchannelservice_notificationchannel_update]