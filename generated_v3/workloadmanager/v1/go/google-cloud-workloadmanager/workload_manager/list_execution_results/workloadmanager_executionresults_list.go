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

// [START workloadmanager_v1_workloadmanager_executionresults_list]

import (
	"context"
	"fmt"
	"io"

	workloadmanager "cloud.google.com/go/workloadmanager/apiv1"
	workloadmanagerpb "cloud.google.com/go/workloadmanager/apiv1/workloadmanagerpb"
	"google.golang.org/api/iterator"
)

// listExecutionResults retrieves evaluation execution results for a specified execution run.
func listExecutionResults(ctx context.Context, w io.Writer, projectID string, locationID string, evaluationID string, executionID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/evaluations/%s/executions/%s", projectID, locationID, evaluationID, executionID)

	client, err := workloadmanager.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &workloadmanagerpb.ListExecutionResultsRequest{
		Parent: parent,
	}

	count := 0
	it := client.ListExecutionResults(ctx, req)
	for {
		result, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListExecutionResults iteration failed: %w", err)
		}
		count++
		fmt.Fprintf(w, "Execution result rule: %s\n", result.GetRule())
	}
	fmt.Fprintf(w, "Total execution results: %d\n", count)

	return nil
}

// [END workloadmanager_v1_workloadmanager_executionresults_list]