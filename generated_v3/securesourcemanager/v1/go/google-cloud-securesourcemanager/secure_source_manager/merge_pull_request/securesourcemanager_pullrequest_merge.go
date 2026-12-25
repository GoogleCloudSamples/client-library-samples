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

// [START securesourcemanager_v1_securesourcemanager_merge_pull_request]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	securesourcemanagerpb "cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/option"
)

// mergePullRequest merges an open pull request in a repository.
func mergePullRequest(ctx context.Context, w io.Writer, locationID string, repositoryID string, pullRequestID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/pullRequests/%s", projectID, locationID, repositoryID, pullRequestID)
	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)

	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient (project=%s, location=%s) failed: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.MergePullRequestRequest{
		Name: name,
	}

	op, err := client.MergePullRequest(ctx, req)
	if err != nil {
		return fmt.Errorf("MergePullRequest (name=%s) failed: %w", name, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait (name=%s) failed: %w", name, err)
	}

	fmt.Fprintf(w, "Merged pull request: %s\n", resp.GetName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", resp.GetCreateTime().AsTime().String())
	}
	fmt.Fprintf(w, "State: %s\n", resp.GetState().String())
	fmt.Fprintf(w, "Title: %s\n", resp.GetTitle())
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_merge_pull_request]