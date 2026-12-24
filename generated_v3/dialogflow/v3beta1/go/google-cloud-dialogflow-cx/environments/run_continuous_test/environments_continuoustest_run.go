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

// [START dialogflow_v3beta1_environments_run_continuous_test]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// runContinuousTest executes continuous testing on the specified Dialogflow CX environment.
func runContinuousTest(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, environmentID string) error {
	environment := fmt.Sprintf("projects/%s/locations/%s/agents/%s/environments/%s", projectID, locationID, agentID, environmentID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewEnvironmentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating environments client for location %q in project %q: %w", locationID, projectID, err)
	}
	defer client.Close()

	req := &cxpb.RunContinuousTestRequest{
		Environment: environment,
	}

	op, err := client.RunContinuousTest(ctx, req)
	if err != nil {
		return fmt.Errorf("running continuous test on environment %q in agent %q location %q project %q: %w", environmentID, agentID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for continuous test on environment %q in agent %q location %q project %q: %w", environmentID, agentID, locationID, projectID, err)
	}

	result := resp.GetContinuousTestResult()
	fmt.Fprintf(w, "Continuous test result: %s\n", result.GetName())
	fmt.Fprintf(w, "Result: %s\n", result.GetResult())

	return nil
}

// [END dialogflow_v3beta1_environments_run_continuous_test]