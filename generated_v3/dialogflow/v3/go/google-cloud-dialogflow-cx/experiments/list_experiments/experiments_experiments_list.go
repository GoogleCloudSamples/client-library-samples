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

// [START dialogflow_v3_experiments_experiments_list]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	"cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listExperiments lists all experiments in the specified Dialogflow CX environment.
func listExperiments(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, environmentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s/environments/%s", projectID, locationID, agentID, environmentID)

	apiEndpoint := fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)
	client, err := cx.NewExperimentsClient(ctx, option.WithEndpoint(apiEndpoint))
	if err != nil {
		return fmt.Errorf("creating experiments client: %w", err)
	}
	defer client.Close()

	req := &cxpb.ListExperimentsRequest{
		Parent: parent,
	}

	it := client.ListExperiments(ctx, req)
	for {
		experiment, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing experiments for environment %q in agent %q (project %q, location %q): %w", environmentID, agentID, projectID, locationID, err)
		}
		fmt.Fprintf(w, "Experiment: %s (%s)\n", experiment.GetName(), experiment.GetDisplayName())
	}

	return nil
}

// [END dialogflow_v3_experiments_experiments_list]