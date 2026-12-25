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

// [START contactcenterinsights_v1_contactcenterinsights_issue_get]

import (
	"context"
	"fmt"
	"io"
	"time"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
	"google.golang.org/api/option"
)

// getIssue retrieves a specific issue from a Contact Center Insights issue model.
func getIssue(ctx context.Context, w io.Writer, projectID string, locationID string, issueModelID string, issueID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/issueModels/%s/issues/%s", projectID, locationID, issueModelID, issueID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-contactcenterinsights.googleapis.com:443", locationID)))
	}

	client, err := contactcenterinsights.NewClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("contactcenterinsights.NewClient(project=%s, location=%s): %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.GetIssueRequest{
		Name: name,
	}

	issue, err := client.GetIssue(ctx, req)
	if err != nil {
		return fmt.Errorf("contactcenterinsights.GetIssue(project=%s, location=%s, issueModel=%s, issue=%s): %w", projectID, locationID, issueModelID, issueID, err)
	}

	fmt.Fprintf(w, "Resource ID: %s\n", issue.GetName())
	fmt.Fprintf(w, "Display name: %s\n", issue.GetDisplayName())
	if issue.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create time: %s\n", issue.GetCreateTime().AsTime().Format(time.RFC3339))
	}

	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_issue_get]
