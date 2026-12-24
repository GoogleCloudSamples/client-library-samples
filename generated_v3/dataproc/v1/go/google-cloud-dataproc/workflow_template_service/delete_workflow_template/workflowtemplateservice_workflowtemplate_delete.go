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

// [START dataproc_v1_workflowtemplateservice_workflowtemplate_delete]

import (
	"context"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/option"
)

// deleteWorkflowTemplate deletes an existing Dataproc workflow template.
func deleteWorkflowTemplate(ctx context.Context, w io.Writer, projectID string, locationID string, workflowTemplateID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/workflowTemplates/%s", projectID, locationID, workflowTemplateID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dataproc.googleapis.com:443", locationID)))
	}

	client, err := dataproc.NewWorkflowTemplateClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating workflow template client: %w", err)
	}
	defer client.Close()

	req := &dataprocpb.DeleteWorkflowTemplateRequest{
		Name: name,
	}

	if err := client.DeleteWorkflowTemplate(ctx, req); err != nil {
		return fmt.Errorf("deleting workflow template %q in project %q, location %q: %w", workflowTemplateID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted workflow template: %s\n", name)
	return nil
}

// [END dataproc_v1_workflowtemplateservice_workflowtemplate_delete]