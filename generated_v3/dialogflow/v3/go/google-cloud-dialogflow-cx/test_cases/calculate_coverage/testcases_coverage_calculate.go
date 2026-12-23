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

// [START dialogflow_v3_testcases_calculate_coverage]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// calculateCoverage calculates test case coverage for intents in a Dialogflow CX agent.
func calculateCoverage(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	agent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)
	coverageType := cxpb.CalculateCoverageRequest_INTENT

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewTestCasesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewTestCasesClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.CalculateCoverageRequest{
		Agent: agent,
		Type:  coverageType,
	}

	resp, err := client.CalculateCoverage(ctx, req)
	if err != nil {
		return fmt.Errorf("CalculateCoverage failed: %w", err)
	}

	if intentCoverage := resp.GetIntentCoverage(); intentCoverage != nil {
		fmt.Fprintf(w, "Coverage score: %f\n", intentCoverage.GetCoverageScore())
		fmt.Fprintf(w, "Intents evaluated: %d\n", len(intentCoverage.GetIntents()))
	}

	return nil
}

// [END dialogflow_v3_testcases_calculate_coverage]