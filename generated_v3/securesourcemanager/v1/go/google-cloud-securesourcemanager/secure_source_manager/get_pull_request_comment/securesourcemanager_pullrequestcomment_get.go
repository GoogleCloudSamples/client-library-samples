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

// [START securesourcemanager_v1_securesourcemanager_pullrequestcomment_get]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	securesourcemanagerpb "cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/option"
)

// getPullRequestComment retrieves a comment on a pull request in Secure Source Manager.
func getPullRequestComment(ctx context.Context, w io.Writer, locationID string, repositoryID string, pullRequestID string, pullRequestCommentID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/pullRequests/%s/pullRequestComments/%s", projectID, locationID, repositoryID, pullRequestID, pullRequestCommentID)
	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)

	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.GetPullRequestCommentRequest{
		Name: name,
	}

	comment, err := client.GetPullRequestComment(ctx, req)
	if err != nil {
		return fmt.Errorf("GetPullRequestComment failed: %w", err)
	}

	fmt.Fprintf(w, "PullRequestComment Name: %s\n", comment.GetName())
	if comment.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", comment.GetCreateTime().AsTime().String())
	}
	if comment.GetUpdateTime() != nil {
		fmt.Fprintf(w, "Update Time: %s\n", comment.GetUpdateTime().AsTime().String())
	}
	if c := comment.GetComment(); c != nil {
		fmt.Fprintf(w, "Comment Body: %s\n", c.GetBody())
	}
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_pullrequestcomment_get]