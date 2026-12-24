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

// [START notebooks_v1_notebookservice_execution_create]

import (
	"context"
	"fmt"
	"io"

	notebooks "cloud.google.com/go/notebooks/apiv1"
	"cloud.google.com/go/notebooks/apiv1/notebookspb"
)

// createExecution creates a notebook execution job in Google Cloud Notebooks.
func createExecution(ctx context.Context, w io.Writer, projectID string, locationID string, executionID string, gcsInputURI string, gcsOutputURI string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	execution := &notebookspb.Execution{
		Description: "Sample notebook execution",
		ExecutionTemplate: &notebookspb.ExecutionTemplate{
			ScaleTier:            notebookspb.ExecutionTemplate_CUSTOM,
			MasterType:           "n1-standard-4",
			InputNotebookFile:    gcsInputURI,
			OutputNotebookFolder: gcsOutputURI,
			ContainerImageUri:    "gcr.io/deeplearning-platform-release/base-cpu",
		},
	}

	client, err := notebooks.NewNotebookClient(ctx)
	if err != nil {
		return fmt.Errorf("creating notebook client: %w", err)
	}
	defer client.Close()

	req := &notebookspb.CreateExecutionRequest{
		Parent:      parent,
		ExecutionId: executionID,
		Execution:   execution,
	}

	op, err := client.CreateExecution(ctx, req)
	if err != nil {
		return fmt.Errorf("creating execution %q in project %q, location %q: %w", executionID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for execution %q in project %q, location %q: %w", executionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created execution: %s\n", resp.GetName())

	return nil
}

// [END notebooks_v1_notebookservice_execution_create]