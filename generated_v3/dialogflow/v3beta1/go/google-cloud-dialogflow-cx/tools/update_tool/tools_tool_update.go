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

// [START dialogflow_v3beta1_tools_tool_update]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateTool updates the description field of an existing Dialogflow CX tool.
func updateTool(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, toolID string) error {
	tool := &cxpb.Tool{
		Name:        fmt.Sprintf("projects/%s/locations/%s/agents/%s/tools/%s", projectID, locationID, agentID, toolID),
		Description: "Updated tool description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	var opts []option.ClientOption
	if locationID != "global" && locationID != "" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewToolsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewToolsClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.UpdateToolRequest{
		Tool:       tool,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateTool(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateTool: %w", err)
	}

	fmt.Fprintf(w, "Updated tool: %s\n", resp.GetName())
	return nil
}

// [END dialogflow_v3beta1_tools_tool_update]