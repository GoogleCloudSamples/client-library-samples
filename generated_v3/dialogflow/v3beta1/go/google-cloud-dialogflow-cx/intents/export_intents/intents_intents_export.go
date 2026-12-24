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

// [START dialogflow_v3beta1_intents_export_intents]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// exportIntents exports the specified intent from a Dialogflow CX agent.
func exportIntents(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, intentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)
	intents := fmt.Sprintf("projects/%s/locations/%s/agents/%s/intents/%s", projectID, locationID, agentID, intentID)
	intentsContentInline := true

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}
	client, err := dialogflow.NewIntentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewIntentsClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.ExportIntentsRequest{
		Parent:  parent,
		Intents: []string{intents},
		Destination: &cxpb.ExportIntentsRequest_IntentsContentInline{
			IntentsContentInline: intentsContentInline,
		},
	}

	op, err := client.ExportIntents(ctx, req)
	if err != nil {
		return fmt.Errorf("ExportIntents: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	if content := resp.GetIntentsContent(); content != nil {
		fmt.Fprintf(w, "Exported intents content size: %d bytes\n", len(content.GetContent()))
	} else if uri := resp.GetIntentsUri(); uri != "" {
		fmt.Fprintf(w, "Exported intents URI: %s\n", uri)
	}

	return nil
}

// [END dialogflow_v3beta1_intents_export_intents]
