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

// [START dialogflow_v3_environments_environment_delete]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// deleteEnvironment deletes an existing custom Dialogflow CX environment.
func deleteEnvironment(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, environmentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/environments/%s", projectID, locationID, agentID, environmentID)

	var clientOptions []option.ClientOption
	if locationID != "" && locationID != "global" {
		clientOptions = append(clientOptions, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewEnvironmentsClient(ctx, clientOptions...)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.DeleteEnvironmentRequest{
		Name: name,
	}

	if err := client.DeleteEnvironment(ctx, req); err != nil {
		return fmt.Errorf("DeleteEnvironment failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted environment: %s\n", name)
	return nil
}

// [END dialogflow_v3_environments_environment_delete]
