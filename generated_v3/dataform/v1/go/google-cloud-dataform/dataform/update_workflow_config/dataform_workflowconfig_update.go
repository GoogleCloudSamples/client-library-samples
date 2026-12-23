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

// [START dataform_v1_dataform_workflowconfig_update]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1"
	"cloud.google.com/go/dataform/apiv1/dataformpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateWorkflowConfig updates an existing Dataform workflow configuration to disable it.
func updateWorkflowConfig(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, workflowConfigID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/workflowConfigs/%s", projectID, locationID, repositoryID, workflowConfigID)

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("dataform.NewClient: %w", err)
	}
	defer client.Close()

	existing, err := client.GetWorkflowConfig(ctx, &dataformpb.GetWorkflowConfigRequest{
		Name: name,
	})
	if err != nil {
		return fmt.Errorf("GetWorkflowConfig: %w", err)
	}

	workflowConfig := &dataformpb.WorkflowConfig{
		Name:          name,
		ReleaseConfig: existing.GetReleaseConfig(),
		Disabled:      true,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"disabled"},
	}

	req := &dataformpb.UpdateWorkflowConfigRequest{
		WorkflowConfig: workflowConfig,
		UpdateMask:     updateMask,
	}

	response, err := client.UpdateWorkflowConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateWorkflowConfig: %w", err)
	}

	fmt.Fprintf(w, "Updated workflow configuration: %s\n", response.GetName())
	if response.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", response.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "Disabled: %t\n", response.GetDisabled())
	fmt.Fprintf(w, "Release Config: %s\n", response.GetReleaseConfig())
	return nil
}

// [END dataform_v1_dataform_workflowconfig_update]