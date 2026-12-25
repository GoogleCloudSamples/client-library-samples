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

// [START dataform_v1beta1_dataform_query_workflow_invocation_actions]

import (
	"context"
	"errors"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1beta1"
	"cloud.google.com/go/dataform/apiv1beta1/dataformpb"
	"google.golang.org/api/iterator"
)

// queryWorkflowInvocationActions queries and lists actions of a Dataform workflow invocation.
func queryWorkflowInvocationActions(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, workflowInvocationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/workflowInvocations/%s", projectID, locationID, repositoryID, workflowInvocationID)

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &dataformpb.QueryWorkflowInvocationActionsRequest{
		Name: name,
	}

	it := client.QueryWorkflowInvocationActions(ctx, req)
	for {
		action, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("querying workflow invocation actions for %q in repository %q (project %q, location %q): %w", workflowInvocationID, repositoryID, projectID, locationID, err)
		}
		fmt.Fprintf(w, "Action target: %s, state: %s\n", action.GetTarget().GetName(), action.GetState())
	}

	return nil
}

// [END dataform_v1beta1_dataform_query_workflow_invocation_actions]