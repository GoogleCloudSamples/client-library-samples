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

// [START dataform_v1beta1_dataform_workflowconfig_create]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1beta1"
	dataformpb "cloud.google.com/go/dataform/apiv1beta1/dataformpb"
)

// createWorkflowConfig creates a new workflow configuration in a Dataform repository.
func createWorkflowConfig(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, workflowConfigID string, releaseConfigID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s", projectID, locationID, repositoryID)

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	// Retrieve the repository service account required when strict act-as checks are enabled.
	repo, err := client.GetRepository(ctx, &dataformpb.GetRepositoryRequest{
		Name: parent,
	})
	if err != nil {
		return fmt.Errorf("GetRepository: %w", err)
	}

	workflowConfig := &dataformpb.WorkflowConfig{
		ReleaseConfig: fmt.Sprintf("%s/releaseConfigs/%s", parent, releaseConfigID),
		CronSchedule:  "0 0 * * *",
		TimeZone:      "UTC",
		InvocationConfig: &dataformpb.InvocationConfig{
			ServiceAccount: repo.GetServiceAccount(),
		},
	}

	req := &dataformpb.CreateWorkflowConfigRequest{
		Parent:           parent,
		WorkflowConfigId: workflowConfigID,
		WorkflowConfig:   workflowConfig,
	}

	resp, err := client.CreateWorkflowConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateWorkflowConfig: %w", err)
	}

	fmt.Fprintf(w, "Created workflow config: %s\n", resp.GetName())
	return nil
}

// [END dataform_v1beta1_dataform_workflowconfig_create]