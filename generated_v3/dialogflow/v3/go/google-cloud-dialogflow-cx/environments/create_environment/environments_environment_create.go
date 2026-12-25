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

// [START dialogflow_v3_environments_environment_create]

import (
	"context"
	"errors"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// createEnvironment creates an environment for the specified Dialogflow CX agent.
func createEnvironment(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)

	// Set the regional endpoint for regional agent locations.
	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	// Dialogflow CX requires a flow version for the start flow in an environment.
	startFlow := fmt.Sprintf("%s/flows/00000000-0000-0000-0000-000000000000", parent)
	versionsClient, err := cx.NewVersionsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating versions client for agent %q in location %q in project %q: %w", agentID, locationID, projectID, err)
	}
	defer versionsClient.Close()

	var versionPath string
	it := versionsClient.ListVersions(ctx, &cxpb.ListVersionsRequest{Parent: startFlow})
	v, err := it.Next()
	if err == nil {
		versionPath = v.GetName()
	} else if errors.Is(err, iterator.Done) {
		op, err := versionsClient.CreateVersion(ctx, &cxpb.CreateVersionRequest{
			Parent: startFlow,
			Version: &cxpb.Version{
				DisplayName: "demo-version",
			},
		})
		if err != nil {
			return fmt.Errorf("creating flow version for agent %q in location %q in project %q: %w", agentID, locationID, projectID, err)
		}
		createdVersion, err := op.Wait(ctx)
		if err != nil {
			return fmt.Errorf("waiting for flow version creation for agent %q in location %q in project %q: %w", agentID, locationID, projectID, err)
		}
		versionPath = createdVersion.GetName()
	} else {
		return fmt.Errorf("listing flow versions for agent %q in location %q in project %q: %w", agentID, locationID, projectID, err)
	}

	environment := &cxpb.Environment{
		DisplayName: "demo-env",
		VersionConfigs: []*cxpb.Environment_VersionConfig{
			{
				Version: versionPath,
			},
		},
	}

	client, err := cx.NewEnvironmentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating environments client for location %q in project %q: %w", locationID, projectID, err)
	}
	defer client.Close()

	req := &cxpb.CreateEnvironmentRequest{
		Parent:      parent,
		Environment: environment,
	}

	op, err := client.CreateEnvironment(ctx, req)
	if err != nil {
		return fmt.Errorf("creating environment %q in agent %q (location %s, project %s): %w", environment.GetDisplayName(), agentID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for environment creation in agent %q (location %s, project %s): %w", agentID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created environment: %s\n", resp.GetName())
	return nil
}

// [END dialogflow_v3_environments_environment_create]