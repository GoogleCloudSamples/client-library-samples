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

// [START securesourcemanager_v1_securesourcemanager_pullrequest_get]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	securesourcemanagerpb "cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/option"
)

// getPullRequest retrieves details of a pull request in Secure Source Manager.
func getPullRequest(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, pullRequestID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/pullRequests/%s", projectID, locationID, repositoryID, pullRequestID)

	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)
	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.GetPullRequestRequest{
		Name: name,
	}

	resp, err := client.GetPullRequest(ctx, req)
	if err != nil {
		return fmt.Errorf("GetPullRequest failed: %w", err)
	}

	fmt.Fprintf(w, "Resource ID: %s\n", resp.GetName())
	fmt.Fprintf(w, "Title: %s\n", resp.GetTitle())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", resp.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "State: %s\n", resp.GetState().String())
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_pullrequest_get]
