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

// [START contactcenterinsights_v1_contactcenterinsights_deploy_issue_model]

import (
	"context"
	"fmt"
	"io"
	"time"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
	longrunningpb "cloud.google.com/go/longrunning/autogen/longrunningpb"
)

// deployIssueModel deploys an existing Contact Center Insights issue model.
func deployIssueModel(ctx context.Context, w io.Writer, projectID string, locationID string, issueModelID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/issueModels/%s", projectID, locationID, issueModelID)

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.DeployIssueModelRequest{
		Name: name,
	}

	op, err := client.DeployIssueModel(ctx, req)
	if err != nil {
		return fmt.Errorf("DeployIssueModel: %w", err)
	}

	for {
		lro, err := client.GetOperation(ctx, &longrunningpb.GetOperationRequest{
			Name: op.Name(),
		})
		if err != nil {
			return fmt.Errorf("GetOperation: %w", err)
		}
		if lro.GetDone() {
			if opErr := lro.GetError(); opErr != nil {
				return fmt.Errorf("DeployIssueModel operation failed: %s", opErr.GetMessage())
			}
			break
		}
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(5 * time.Second):
		}
	}

	fmt.Fprintf(w, "Deployed issue model: %s\n", name)

	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_deploy_issue_model]
