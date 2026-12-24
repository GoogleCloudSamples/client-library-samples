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

// [START dialogflow_v3beta1_deployments_deployments_list]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listDeployments lists all deployments in a Dialogflow CX environment.
func listDeployments(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, environmentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s/environments/%s", projectID, locationID, agentID, environmentID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewDeploymentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating deployments client for project %q, location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &cxpb.ListDeploymentsRequest{
		Parent: parent,
	}

	it := client.ListDeployments(ctx, req)
	var count int
	for {
		deployment, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing deployments for environment %q in agent %q, location %q, project %q: %w", environmentID, agentID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Deployment: %s\n", deployment.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintf(w, "No deployments found in environment %s\n", environmentID)
	}

	return nil
}

// [END dialogflow_v3beta1_deployments_deployments_list]