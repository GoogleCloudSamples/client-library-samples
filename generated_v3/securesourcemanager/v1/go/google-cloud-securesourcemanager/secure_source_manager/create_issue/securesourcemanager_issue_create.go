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

// [START securesourcemanager_v1_securesourcemanager_issue_create]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	"cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/option"
)

// createIssue creates an issue in a Secure Source Manager repository.
func createIssue(ctx context.Context, w io.Writer, locationID string, repositoryID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s", projectID, locationID, repositoryID)
	issue := &securesourcemanagerpb.Issue{
		Title: "Bug: Fix auth handler error",
		Body:  "Authentication handler returns an internal error on expired token.",
	}

	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)
	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.CreateIssueRequest{
		Parent: parent,
		Issue:  issue,
	}

	op, err := client.CreateIssue(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateIssue failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created issue: %s\n", resp.GetName())
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_issue_create]