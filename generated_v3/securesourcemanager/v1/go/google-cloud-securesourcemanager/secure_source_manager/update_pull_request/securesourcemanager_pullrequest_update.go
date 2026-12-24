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

// [START securesourcemanager_v1_securesourcemanager_pullrequest_update]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	securesourcemanagerpb "cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updatePullRequest updates the description of an existing pull request.
func updatePullRequest(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, pullRequestID string) error {
	pullRequest := &securesourcemanagerpb.PullRequest{
		Name: fmt.Sprintf("projects/%s/locations/%s/repositories/%s/pullRequests/%s", projectID, locationID, repositoryID, pullRequestID),
		Body: "Updated pull request description.",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"body"},
	}

	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)
	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.UpdatePullRequestRequest{
		PullRequest: pullRequest,
		UpdateMask:  updateMask,
	}

	op, err := client.UpdatePullRequest(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdatePullRequest failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated pull request: %s\n", resp.GetName())

	return nil
}

// [END securesourcemanager_v1_securesourcemanager_pullrequest_update]
