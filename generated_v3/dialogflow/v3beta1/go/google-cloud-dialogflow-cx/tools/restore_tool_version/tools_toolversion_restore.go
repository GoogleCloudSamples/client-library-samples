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

// [START dialogflow_v3beta1_tools_restore_tool_version]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// restoreToolVersion restores an agent tool to a specified version.
func restoreToolVersion(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, toolID string, versionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/tools/%s/versions/%s", projectID, locationID, agentID, toolID, versionID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewToolsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewToolsClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.RestoreToolVersionRequest{
		Name: name,
	}

	resp, err := client.RestoreToolVersion(ctx, req)
	if err != nil {
		return fmt.Errorf("RestoreToolVersion failed: %w", err)
	}

	tool := resp.GetTool()
	fmt.Fprintf(w, "Restored tool version: %s\n", name)
	fmt.Fprintf(w, "Display Name: %s\n", tool.GetDisplayName())
	fmt.Fprintf(w, "Tool Name: %s\n", tool.GetName())
	fmt.Fprintf(w, "Tool Type: %s\n", tool.GetToolType())
	return nil
}

// [END dialogflow_v3beta1_tools_restore_tool_version]