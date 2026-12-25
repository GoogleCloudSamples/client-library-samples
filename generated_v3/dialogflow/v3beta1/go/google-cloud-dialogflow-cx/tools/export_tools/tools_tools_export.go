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

// [START dialogflow_v3beta1_tools_export_tools]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	"cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// exportTools exports tools from a Dialogflow CX agent.
func exportTools(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, toolID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)
	tools := []string{fmt.Sprintf("%s/tools/%s", parent, toolID)}
	toolsContentInline := true

	var opts []option.ClientOption
	if locationID != "global" && locationID != "" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewToolsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating ToolsClient for project %q, location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &cxpb.ExportToolsRequest{
		Parent: parent,
		Tools:  tools,
		Destination: &cxpb.ExportToolsRequest_ToolsContentInline{
			ToolsContentInline: toolsContentInline,
		},
	}

	op, err := client.ExportTools(ctx, req)
	if err != nil {
		return fmt.Errorf("exporting tool %q in project %q, location %q, agent %q: %w", toolID, projectID, locationID, agentID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for tool %q export in project %q, location %q, agent %q: %w", toolID, projectID, locationID, agentID, err)
	}

	if content := resp.GetToolsContent(); content != nil {
		fmt.Fprintf(w, "Exported %d bytes of inline tool content for tool %q.\n", len(content.GetContent()), toolID)
	} else if uri := resp.GetToolsUri(); uri != "" {
		fmt.Fprintf(w, "Exported tool %q to %s.\n", toolID, uri)
	} else {
		fmt.Fprintf(w, "Exported tool %q successfully.\n", toolID)
	}

	return nil
}

// [END dialogflow_v3beta1_tools_export_tools]