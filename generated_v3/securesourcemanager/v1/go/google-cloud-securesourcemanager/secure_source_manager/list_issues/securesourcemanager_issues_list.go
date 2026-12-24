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

// [START securesourcemanager_v1_securesourcemanager_issues_list]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	securesourcemanagerpb "cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listIssues lists all issues in a Secure Source Manager repository.
func listIssues(ctx context.Context, w io.Writer, locationID string, repositoryID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s", projectID, locationID, repositoryID)

	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)
	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.ListIssuesRequest{
		Parent: parent,
	}

	it := client.ListIssues(ctx, req)
	count := 0
	for {
		issue, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate issues: %w", err)
		}
		fmt.Fprintf(w, "Found issue: %s\n", issue.GetName())
		count++
	}
	fmt.Fprintf(w, "Listed %d issues in %s\n", count, parent)

	return nil
}

// [END securesourcemanager_v1_securesourcemanager_issues_list]