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

// [START dialogflow_v3_testcases_testcaseresult_get]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// getTestCaseResult gets a test case result using the Dialogflow CX API.
func getTestCaseResult(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, testCaseID string, testCaseResultID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/testCases/%s/results/%s", projectID, locationID, agentID, testCaseID, testCaseResultID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewTestCasesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating test cases client: %w", err)
	}
	defer client.Close()

	req := &cxpb.GetTestCaseResultRequest{
		Name: name,
	}

	result, err := client.GetTestCaseResult(ctx, req)
	if err != nil {
		return fmt.Errorf("getting test case result %q for test case %q in agent %q (project %q, location %q): %w", testCaseResultID, testCaseID, agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved test case result: %s\n", result.GetName())
	fmt.Fprintf(w, "Test result status: %s\n", result.GetTestResult())

	return nil
}

// [END dialogflow_v3_testcases_testcaseresult_get]