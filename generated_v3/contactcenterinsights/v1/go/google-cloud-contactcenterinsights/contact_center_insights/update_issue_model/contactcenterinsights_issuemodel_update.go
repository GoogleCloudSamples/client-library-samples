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

// [START contactcenterinsights_v1_contactcenterinsights_issuemodel_update]

import (
	"context"
	"fmt"
	"io"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateIssueModel updates the display name of an existing issue model in Contact Center Insights.
func updateIssueModel(ctx context.Context, w io.Writer, projectID string, locationID string, issueModelID string) error {
	issueModel := &contactcenterinsightspb.IssueModel{
		Name:        fmt.Sprintf("projects/%s/locations/%s/issueModels/%s", projectID, locationID, issueModelID),
		DisplayName: "Updated Issue Model",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.UpdateIssueModelRequest{
		IssueModel: issueModel,
		UpdateMask: updateMask,
	}

	response, err := client.UpdateIssueModel(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateIssueModel: %w", err)
	}

	fmt.Fprintf(w, "Updated issue model: %s\n", response.GetName())
	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_issuemodel_update]