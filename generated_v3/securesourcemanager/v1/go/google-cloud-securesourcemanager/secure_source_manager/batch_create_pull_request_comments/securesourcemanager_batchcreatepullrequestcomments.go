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

// [START securesourcemanager_v1_securesourcemanager_pullrequestcomments_batchcreate]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	"cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/option"
)

// batchCreatePullRequestComments creates comments on a pull request in batch.
func batchCreatePullRequestComments(ctx context.Context, w io.Writer, locationID string, repositoryID string, pullRequestID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/pullRequests/%s", projectID, locationID, repositoryID, pullRequestID)

	review := &securesourcemanagerpb.PullRequestComment_Review{
		ActionType: securesourcemanagerpb.PullRequestComment_Review_COMMENT,
		Body:       "Review comments",
	}
	comment := &securesourcemanagerpb.PullRequestComment{
		CommentDetail: &securesourcemanagerpb.PullRequestComment_Review_{
			Review: review,
		},
	}
	requests := []*securesourcemanagerpb.CreatePullRequestCommentRequest{
		{
			Parent:             parent,
			PullRequestComment: comment,
		},
	}

	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)
	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.BatchCreatePullRequestCommentsRequest{
		Parent:   parent,
		Requests: requests,
	}

	op, err := client.BatchCreatePullRequestComments(ctx, req)
	if err != nil {
		return fmt.Errorf("BatchCreatePullRequestComments failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	for _, c := range resp.GetPullRequestComments() {
		fmt.Fprintf(w, "Created pull request comment: %s (createTime: %s)\n", c.GetName(), c.GetCreateTime().AsTime())
	}
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_pullrequestcomments_batchcreate]