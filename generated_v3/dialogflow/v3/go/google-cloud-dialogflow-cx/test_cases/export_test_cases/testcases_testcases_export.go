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

// [START dialogflow_v3_testcases_export_test_cases]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	"cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// exportTestCases exports test cases from a Dialogflow CX agent.
func exportTestCases(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewTestCasesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating TestCasesClient for project %q, location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &cxpb.ExportTestCasesRequest{
		Parent:     parent,
		DataFormat: cxpb.ExportTestCasesRequest_JSON,
	}

	op, err := client.ExportTestCases(ctx, req)
	if err != nil {
		return fmt.Errorf("exporting test cases for agent %q in project %q, location %q: %w", agentID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for export test cases operation for agent %q in project %q, location %q: %w", agentID, projectID, locationID, err)
	}

	if gcsURI := resp.GetGcsUri(); gcsURI != "" {
		fmt.Fprintf(w, "Exported test cases to %s\n", gcsURI)
	} else {
		fmt.Fprintf(w, "Exported %d bytes of test cases\n", len(resp.GetContent()))
	}

	return nil
}

// [END dialogflow_v3_testcases_export_test_cases]