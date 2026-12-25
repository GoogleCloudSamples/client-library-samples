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

// [START dataform_v1beta1_dataform_workflowinvocations_list]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1beta1"
	"cloud.google.com/go/dataform/apiv1beta1/dataformpb"
	"google.golang.org/api/iterator"
)

// listWorkflowInvocations lists workflow invocations in a Dataform repository.
func listWorkflowInvocations(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s", projectID, locationID, repositoryID)

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating dataform client: %w", err)
	}
	defer client.Close()

	req := &dataformpb.ListWorkflowInvocationsRequest{
		Parent: parent,
	}

	it := client.ListWorkflowInvocations(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing workflow invocations for repository %q in location %q and project %q: %w", repositoryID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Workflow invocation: %s, State: %s\n", resp.GetName(), resp.GetState())
		count++
	}

	if count == 0 {
		fmt.Fprintln(w, "No workflow invocations found.")
	}

	return nil
}

// [END dataform_v1beta1_dataform_workflowinvocations_list]