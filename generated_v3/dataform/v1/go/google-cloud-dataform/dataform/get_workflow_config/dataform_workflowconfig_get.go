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

// [START dataform_v1_dataform_workflowconfig_get]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1"
	"cloud.google.com/go/dataform/apiv1/dataformpb"
)

// getWorkflowConfig gets a workflow configuration from a Dataform repository.
func getWorkflowConfig(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, workflowConfigID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/workflowConfigs/%s", projectID, locationID, repositoryID, workflowConfigID)

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating dataform client: %w", err)
	}
	defer client.Close()

	req := &dataformpb.GetWorkflowConfigRequest{
		Name: name,
	}

	workflowConfig, err := client.GetWorkflowConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("getting workflow config %q in repository %q, location %q, project %q: %w", workflowConfigID, repositoryID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved workflow config: %s\n", workflowConfig.GetName())
	return nil
}

// [END dataform_v1_dataform_workflowconfig_get]