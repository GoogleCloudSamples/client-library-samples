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

// [START dialogflow_v3_tools_toolversion_delete]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// deleteToolVersion deletes a specified version of a Dialogflow CX tool.
func deleteToolVersion(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, toolID string, versionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/tools/%s/versions/%s", projectID, locationID, agentID, toolID, versionID)

	var clientOpts []option.ClientOption
	if locationID != "" && locationID != "global" {
		clientOpts = append(clientOpts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewToolsClient(ctx, clientOpts...)
	if err != nil {
		return fmt.Errorf("NewToolsClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.DeleteToolVersionRequest{
		Name: name,
	}

	if err := client.DeleteToolVersion(ctx, req); err != nil {
		return fmt.Errorf("DeleteToolVersion: %w", err)
	}

	fmt.Fprintf(w, "Deleted tool version: %s\n", name)
	return nil
}

// [END dialogflow_v3_tools_toolversion_delete]