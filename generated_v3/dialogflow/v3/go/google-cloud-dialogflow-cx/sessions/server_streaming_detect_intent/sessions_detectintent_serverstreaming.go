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

// [START dialogflow_v3_sessions_server_streaming_detect_intent]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	"cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// Use the ServerStreamingDetectIntent method.
func serverStreamingDetectIntent(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, sessionID string) error {
	session := fmt.Sprintf("projects/%s/locations/%s/agents/%s/sessions/%s", projectID, locationID, agentID, sessionID)

	queryInput := &cxpb.QueryInput{
		Input: &cxpb.QueryInput_Text{
			Text: &cxpb.TextInput{
				Text: "hello",
			},
		},
		LanguageCode: "en",
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewSessionsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating sessions client: %w", err)
	}
	defer client.Close()

	req := &cxpb.DetectIntentRequest{
		Session:    session,
		QueryInput: queryInput,
	}

	stream, err := client.ServerStreamingDetectIntent(ctx, req)
	if err != nil {
		return fmt.Errorf("detecting intent with server streaming for session %q in agent %q (project %q, location %q): %w", sessionID, agentID, projectID, locationID, err)
	}

	for {
		resp, err := stream.Recv()
		if err == io.EOF {
			break
		}
		if err != nil {
			return fmt.Errorf("receiving streaming response for session %q in agent %q (project %q, location %q): %w", sessionID, agentID, projectID, locationID, err)
		}

		fmt.Fprintf(w, "Response ID: %s\n", resp.GetResponseId())
		qr := resp.GetQueryResult()
		if qr == nil {
			continue
		}

		if intent := qr.GetIntent(); intent != nil {
			fmt.Fprintf(w, "Triggered intent: %s\n", intent.GetDisplayName())
		}
		for _, msg := range qr.GetResponseMessages() {
			txt := msg.GetText()
			if txt == nil {
				continue
			}
			for _, text := range txt.GetText() {
				fmt.Fprintf(w, "Agent response: %s\n", text)
			}
		}
	}

	return nil
}

// [END dialogflow_v3_sessions_server_streaming_detect_intent]