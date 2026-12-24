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

// [START clouddeploy_v1_clouddeploy_automation_update]

import (
	"context"
	"fmt"
	"io"

	deploy "cloud.google.com/go/deploy/apiv1"
	"cloud.google.com/go/deploy/apiv1/deploypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateAutomation updates an existing Cloud Deploy automation.
func updateAutomation(ctx context.Context, w io.Writer, projectID string, locationID string, deliveryPipelineID string, automationID string) error {
	client, err := deploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudDeployClient: %w", err)
	}
	defer client.Close()

	automation := &deploypb.Automation{
		Name:        fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s/automations/%s", projectID, locationID, deliveryPipelineID, automationID),
		Description: "Updated automation description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &deploypb.UpdateAutomationRequest{
		Automation: automation,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateAutomation(ctx, req)
	if err != nil {
		return fmt.Errorf("updating automation %q in pipeline %q, location %q, project %q: %w", automationID, deliveryPipelineID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for automation %q update in pipeline %q, location %q, project %q: %w", automationID, deliveryPipelineID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated automation: %s\n", resp.GetName())

	return nil
}

// [END clouddeploy_v1_clouddeploy_automation_update]