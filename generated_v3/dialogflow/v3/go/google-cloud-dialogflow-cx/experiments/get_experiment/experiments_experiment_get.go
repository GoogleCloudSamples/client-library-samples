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

// [START dialogflow_v3_experiments_experiment_get]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// getExperiment retrieves an existing experiment from Dialogflow CX.
func getExperiment(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, environmentID string, experimentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/environments/%s/experiments/%s", projectID, locationID, agentID, environmentID, experimentID)

	apiEndpoint := fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)
	client, err := cx.NewExperimentsClient(ctx, option.WithEndpoint(apiEndpoint))
	if err != nil {
		return fmt.Errorf("creating ExperimentsClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.GetExperimentRequest{
		Name: name,
	}

	experiment, err := client.GetExperiment(ctx, req)
	if err != nil {
		return fmt.Errorf("getting experiment %q in project %q, location %q: %w", experimentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved experiment: %s (%s)\n", experiment.GetDisplayName(), experiment.GetName())

	return nil
}

// [END dialogflow_v3_experiments_experiment_get]