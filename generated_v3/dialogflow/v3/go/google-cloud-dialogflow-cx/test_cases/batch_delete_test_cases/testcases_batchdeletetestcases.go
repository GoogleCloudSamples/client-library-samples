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

// [START dialogflow_v3_testcases_testcases_batchdelete]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// batchDeleteTestCases deletes one or more test cases from a Dialogflow CX agent.
func batchDeleteTestCases(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, testCaseID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)
	names := []string{
		fmt.Sprintf("projects/%s/locations/%s/agents/%s/testCases/%s", projectID, locationID, agentID, testCaseID),
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewTestCasesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating TestCasesClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.BatchDeleteTestCasesRequest{
		Parent: parent,
		Names:  names,
	}

	if err := client.BatchDeleteTestCases(ctx, req); err != nil {
		return fmt.Errorf("batch deleting test case %q for agent %q in project %q, location %q: %w", testCaseID, agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted test case %s\n", testCaseID)

	return nil
}

// [END dialogflow_v3_testcases_testcases_batchdelete]