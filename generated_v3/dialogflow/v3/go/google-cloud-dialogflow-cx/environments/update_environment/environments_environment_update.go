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

// [START dialogflow_v3_environments_environment_update]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateEnvironment demonstrates updating an existing Dialogflow CX environment.
func updateEnvironment(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, environmentID string) error {
	environment := &cxpb.Environment{
		Name:        fmt.Sprintf("projects/%s/locations/%s/agents/%s/environments/%s", projectID, locationID, agentID, environmentID),
		Description: "Updated description for the environment",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewEnvironmentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating EnvironmentsClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.UpdateEnvironmentRequest{
		Environment: environment,
		UpdateMask:  updateMask,
	}

	op, err := client.UpdateEnvironment(ctx, req)
	if err != nil {
		return fmt.Errorf("updating environment %q in agent %q (project %q, location %q): %w", environmentID, agentID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for update of environment %q in agent %q (project %q, location %q): %w", environmentID, agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated environment: %s\n", resp.GetName())

	return nil
}

// [END dialogflow_v3_environments_environment_update]