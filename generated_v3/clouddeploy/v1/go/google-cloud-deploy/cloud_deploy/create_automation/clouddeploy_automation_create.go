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

// [START clouddeploy_v1_clouddeploy_automation_create]

import (
	"context"
	"fmt"
	"io"

	deploy "cloud.google.com/go/deploy/apiv1"
	"cloud.google.com/go/deploy/apiv1/deploypb"
)

// createAutomation creates an automation for a Cloud Deploy delivery pipeline.
func createAutomation(ctx context.Context, w io.Writer, projectID string, automationID string, serviceAccount string, deliveryPipelineID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s", projectID, locationID, deliveryPipelineID)

	rule := &deploypb.AutomationRule{
		Rule: &deploypb.AutomationRule_PromoteReleaseRule{
			PromoteReleaseRule: &deploypb.PromoteReleaseRule{
				Id:                  "promote-release",
				DestinationTargetId: "@next",
			},
		},
	}

	selector := &deploypb.AutomationResourceSelector{
		Targets: []*deploypb.TargetAttribute{
			{Id: "*"},
		},
	}

	automation := &deploypb.Automation{
		Description:    "Quickstart sample automation",
		ServiceAccount: serviceAccount,
		Selector:       selector,
		Rules:          []*deploypb.AutomationRule{rule},
	}

	client, err := deploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Cloud Deploy client: %w", err)
	}
	defer client.Close()

	req := &deploypb.CreateAutomationRequest{
		Parent:       parent,
		AutomationId: automationID,
		Automation:   automation,
	}

	op, err := client.CreateAutomation(ctx, req)
	if err != nil {
		return fmt.Errorf("creating automation %q in pipeline %q (project %q, location %q): %w", automationID, deliveryPipelineID, projectID, locationID, err)
	}

	createdAutomation, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for automation %q creation in pipeline %q (project %q, location %q): %w", automationID, deliveryPipelineID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created automation: %s\n", createdAutomation.GetName())
	return nil
}

// [END clouddeploy_v1_clouddeploy_automation_create]