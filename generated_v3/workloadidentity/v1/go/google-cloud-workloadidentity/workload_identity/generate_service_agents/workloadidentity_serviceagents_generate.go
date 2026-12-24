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

// [START workloadidentity_v1_workloadidentity_generate_service_agents]

import (
	"context"
	"fmt"
	"io"
	"strconv"
	"strings"

	resourcemanager "cloud.google.com/go/resourcemanager/apiv3"
	resourcemanagerpb "cloud.google.com/go/resourcemanager/apiv3/resourcemanagerpb"
	workloadidentity "cloud.google.com/go/workloadidentity/apiv1"
	"cloud.google.com/go/workloadidentity/apiv1/workloadidentitypb"
)

// generateServiceAgents generates service agents for a service producer in a project.
func generateServiceAgents(ctx context.Context, w io.Writer, projectID string, locationID string, serviceProducerID string) error {
	projectNumber := projectID
	if _, err := strconv.ParseInt(projectID, 10, 64); err != nil {
		crmClient, err := resourcemanager.NewProjectsClient(ctx)
		if err != nil {
			return fmt.Errorf("creating resource manager client for project %q: %w", projectID, err)
		}
		defer crmClient.Close()

		proj, err := crmClient.GetProject(ctx, &resourcemanagerpb.GetProjectRequest{
			Name: fmt.Sprintf("projects/%s", projectID),
		})
		if err != nil {
			return fmt.Errorf("getting project %q: %w", projectID, err)
		}
		projectNumber = strings.TrimPrefix(proj.GetName(), "projects/")
	}

	parent := fmt.Sprintf("projects/%s/locations/%s/serviceProducers/%s", projectNumber, locationID, serviceProducerID)

	client, err := workloadidentity.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating workload identity client for project %q in location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &workloadidentitypb.GenerateServiceAgentsRequest{
		Parent: parent,
	}

	op, err := client.GenerateServiceAgents(ctx, req)
	if err != nil {
		return fmt.Errorf("generating service agents for %q in project %q and location %q: %w", serviceProducerID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for service agent generation for %q in project %q and location %q: %w", serviceProducerID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Generated service agents for %s: %v\n", parent, resp)
	return nil
}

// [END workloadidentity_v1_workloadidentity_generate_service_agents]