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

// [START dataproc_v1_workflowtemplateservice_instantiate_workflow_template]

import (
	"context"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	dataprocpb "cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/option"
)

// instantiateWorkflowTemplate instantiates a Dataproc workflow template and waits for the operation to complete.
func instantiateWorkflowTemplate(ctx context.Context, w io.Writer, projectID string, locationID string, workflowTemplateID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/workflowTemplates/%s", projectID, locationID, workflowTemplateID)

	endpoint := "dataproc.googleapis.com:443"
	if locationID != "global" {
		endpoint = fmt.Sprintf("%s-dataproc.googleapis.com:443", locationID)
	}

	client, err := dataproc.NewWorkflowTemplateClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewWorkflowTemplateClient failed: %w", err)
	}
	defer client.Close()

	req := &dataprocpb.InstantiateWorkflowTemplateRequest{
		Name: name,
	}

	op, err := client.InstantiateWorkflowTemplate(ctx, req)
	if err != nil {
		return fmt.Errorf("InstantiateWorkflowTemplate failed: %w", err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Instantiated workflow template: %s\n", name)
	return nil
}

// [END dataproc_v1_workflowtemplateservice_instantiate_workflow_template]