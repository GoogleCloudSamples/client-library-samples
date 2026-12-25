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

// [START osconfig_v1_agentendpointservice_receive_task_notification]

import (
	"context"
	"fmt"
	"io"
	"strings"

	agentendpoint "cloud.google.com/go/osconfig/agentendpoint/apiv1"
	"cloud.google.com/go/osconfig/agentendpoint/apiv1/agentendpointpb"
	"google.golang.org/api/option"
)

// receiveTaskNotification demonstrates how to receive task notifications for an agent.
func receiveTaskNotification(ctx context.Context, w io.Writer, instanceIDToken string) error {
	agentVersion := "1.0.0"

	// The AgentEndpointService authenticates via the instance identity token in the
	// request payload, so the client must be created without OAuth credentials.
	client, err := agentendpoint.NewClient(ctx, option.WithoutAuthentication())
	if err != nil {
		return fmt.Errorf("creating agent endpoint client: %w", err)
	}
	defer client.Close()

	req := &agentendpointpb.ReceiveTaskNotificationRequest{
		InstanceIdToken: strings.TrimSpace(instanceIDToken),
		AgentVersion:    agentVersion,
	}

	stream, err := client.ReceiveTaskNotification(ctx, req)
	if err != nil {
		return fmt.Errorf("receiving task notifications: %w", err)
	}

	resp, err := stream.Recv()
	if err != nil {
		return fmt.Errorf("reading task notification: %w", err)
	}

	fmt.Fprintf(w, "Task notification received: %v\n", resp)
	return nil
}

// [END osconfig_v1_agentendpointservice_receive_task_notification]