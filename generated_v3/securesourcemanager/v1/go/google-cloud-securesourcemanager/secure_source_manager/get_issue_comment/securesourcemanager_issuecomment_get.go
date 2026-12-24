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

// [START securesourcemanager_v1_securesourcemanager_issuecomment_get]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	securesourcemanagerpb "cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
)

// getIssueComment retrieves an issue comment from a Secure Source Manager repository.
func getIssueComment(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, issueID string, issueCommentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/issues/%s/issueComments/%s", projectID, locationID, repositoryID, issueID, issueCommentID)

	client, err := securesourcemanager.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.GetIssueCommentRequest{
		Name: name,
	}

	comment, err := client.GetIssueComment(ctx, req)
	if err != nil {
		return fmt.Errorf("GetIssueComment: %w", err)
	}

	fmt.Fprintf(w, "Retrieved issue comment: %s\n", comment.GetName())
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_issuecomment_get]
