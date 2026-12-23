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

// [START dialogflow_v3_versions_version_create]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// createVersion creates a version in the specified Dialogflow CX flow.
func createVersion(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, flowID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s/flows/%s", projectID, locationID, agentID, flowID)
	version := &cxpb.Version{
		DisplayName: "example-version",
		Description: "Example flow version description",
	}

	var clientOpts []option.ClientOption
	if locationID != "global" {
		clientOpts = append(clientOpts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewVersionsClient(ctx, clientOpts...)
	if err != nil {
		return fmt.Errorf("creating versions client for location %q: %w", locationID, err)
	}
	defer client.Close()

	req := &cxpb.CreateVersionRequest{
		Parent:  parent,
		Version: version,
	}

	op, err := client.CreateVersion(ctx, req)
	if err != nil {
		return fmt.Errorf("creating version in flow %q for agent %q in project %q and location %q: %w", flowID, agentID, projectID, locationID, err)
	}

	res, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for version creation in flow %q for agent %q in project %q and location %q: %w", flowID, agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created version: %s\n", res.GetName())

	return nil
}

// [END dialogflow_v3_versions_version_create]