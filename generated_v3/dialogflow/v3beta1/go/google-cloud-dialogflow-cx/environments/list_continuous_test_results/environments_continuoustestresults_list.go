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

// [START dialogflow_v3beta1_environments_continuoustestresults_list]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listContinuousTestResults lists continuous test execution results in a Dialogflow CX environment.
func listContinuousTestResults(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, environmentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s/environments/%s", projectID, locationID, agentID, environmentID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewEnvironmentsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.ListContinuousTestResultsRequest{
		Parent: parent,
	}

	it := client.ListContinuousTestResults(ctx, req)
	count := 0
	for {
		result, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate continuous test results: %w", err)
		}
		count++
		fmt.Fprintf(w, "Continuous test result: %s (result: %s)\n", result.GetName(), result.GetResult())
	}
	fmt.Fprintf(w, "Listed %d continuous test result(s) for environment %s\n", count, environmentID)

	return nil
}

// [END dialogflow_v3beta1_environments_continuoustestresults_list]