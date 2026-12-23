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

// [START dialogflow_v3beta1_experiments_start_experiment]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// startExperiment starts an existing draft experiment in a Dialogflow CX environment.
func startExperiment(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, environmentID string, experimentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/environments/%s/experiments/%s", projectID, locationID, agentID, environmentID, experimentID)

	var clientOpts []option.ClientOption
	if locationID != "global" {
		clientOpts = append(clientOpts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewExperimentsClient(ctx, clientOpts...)
	if err != nil {
		return fmt.Errorf("NewExperimentsClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.StartExperimentRequest{
		Name: name,
	}

	experiment, err := client.StartExperiment(ctx, req)
	if err != nil {
		return fmt.Errorf("StartExperiment failed: %w", err)
	}

	fmt.Fprintf(w, "Started experiment: %s\n", experiment.GetName())
	fmt.Fprintf(w, "Experiment state: %s\n", experiment.GetState())

	return nil
}

// [END dialogflow_v3beta1_experiments_start_experiment]