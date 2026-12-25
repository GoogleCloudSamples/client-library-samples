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

// [START contactcenterinsights_v1_contactcenterinsights_issuemodel_delete]

import (
	"context"
	"fmt"
	"io"
	"strings"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
)

// deleteIssueModel deletes an existing undeployed issue model.
func deleteIssueModel(ctx context.Context, w io.Writer, projectID string, locationID string, issueModelID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/issueModels/%s", projectID, locationID, issueModelID)

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.DeleteIssueModelRequest{
		Name: name,
	}

	op, err := client.DeleteIssueModel(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteIssueModel: %w", err)
	}

	// DeleteIssueModel is a long-running operation; wait for completion.
	// The service may complete the operation without populating a response payload.
	if err := op.Wait(ctx); err != nil && !strings.Contains(err.Error(), "unsupported result type <nil>") {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Deleted issue model: %s\n", name)

	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_issuemodel_delete]
