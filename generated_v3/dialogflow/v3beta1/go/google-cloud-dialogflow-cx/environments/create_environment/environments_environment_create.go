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

// [START dialogflow_v3beta1_environments_environment_create]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// createEnvironment demonstrates how to create a new environment in a Dialogflow CX agent.
func createEnvironment(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	// Dialogflow CX requires at least one version config for the default start flow.
	flowPath := fmt.Sprintf("%s/flows/00000000-0000-0000-0000-000000000000", parent)
	versionsClient, err := cx.NewVersionsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating versions client for agent %q in project %q and location %q: %w", agentID, projectID, locationID, err)
	}
	defer versionsClient.Close()

	var versionName string
	it := versionsClient.ListVersions(ctx, &cxpb.ListVersionsRequest{Parent: flowPath})
	if v, err := it.Next(); err == nil {
		versionName = v.GetName()
	} else if err == iterator.Done {
		op, err := versionsClient.CreateVersion(ctx, &cxpb.CreateVersionRequest{
			Parent: flowPath,
			Version: &cxpb.Version{
				DisplayName: "v1",
				Description: "Initial version",
			},
		})
		if err != nil {
			return fmt.Errorf("creating version for flow %q in agent %q and project %q: %w", flowPath, agentID, projectID, err)
		}
		v, err := op.Wait(ctx)
		if err != nil {
			return fmt.Errorf("waiting for version creation for flow %q in agent %q and project %q: %w", flowPath, agentID, projectID, err)
		}
		versionName = v.GetName()
	} else {
		return fmt.Errorf("listing versions for flow %q in agent %q and project %q: %w", flowPath, agentID, projectID, err)
	}

	environment := &cxpb.Environment{
		DisplayName: "production",
		Description: "Production environment for the Dialogflow CX agent",
		VersionConfigs: []*cxpb.Environment_VersionConfig{
			{
				Version: versionName,
			},
		},
	}

	client, err := cx.NewEnvironmentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating environments client for agent %q in project %q and location %q: %w", agentID, projectID, locationID, err)
	}
	defer client.Close()

	req := &cxpb.CreateEnvironmentRequest{
		Parent:      parent,
		Environment: environment,
	}

	op, err := client.CreateEnvironment(ctx, req)
	if err != nil {
		return fmt.Errorf("creating environment for agent %q in project %q and location %q: %w", agentID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for environment creation for agent %q in project %q and location %q: %w", agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created environment: %s\n", resp.GetName())

	return nil
}

// [END dialogflow_v3beta1_environments_environment_create]