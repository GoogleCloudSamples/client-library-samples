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

// [START contactcenterinsights_v1_contactcenterinsights_undeploy_issue_model]

import (
	"context"
	"fmt"
	"io"
	"strings"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
	"google.golang.org/api/option"
)

// undeployIssueModel undeploys an existing issue model.
func undeployIssueModel(ctx context.Context, w io.Writer, projectID string, locationID string, issueModelID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/issueModels/%s", projectID, locationID, issueModelID)

	// Contact Center Insights requires the regional endpoint.
	endpoint := fmt.Sprintf("%s-contactcenterinsights.googleapis.com:443", locationID)
	client, err := contactcenterinsights.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.UndeployIssueModelRequest{
		Name: name,
	}

	op, err := client.UndeployIssueModel(ctx, req)
	if err != nil {
		return fmt.Errorf("UndeployIssueModel: %w", err)
	}

	if _, err := op.Wait(ctx); err != nil {
		// UndeployIssueModelResponse is empty and the server may omit the response payload on completion.
		if !op.Done() || !strings.Contains(err.Error(), "unsupported result type <nil>") {
			return fmt.Errorf("Wait: %w", err)
		}
	}

	fmt.Fprintf(w, "Undeployed issue model: %s\n", name)

	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_undeploy_issue_model]