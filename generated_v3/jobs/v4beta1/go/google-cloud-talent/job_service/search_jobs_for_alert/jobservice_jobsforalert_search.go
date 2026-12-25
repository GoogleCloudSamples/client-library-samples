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

// [START jobs_v4beta1_jobservice_jobsforalert_search]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4beta1"
	"cloud.google.com/go/talent/apiv4beta1/talentpb"
	"google.golang.org/api/iterator"
)

// searchJobsForAlert searches for jobs matching an alert query within a tenant.
func searchJobsForAlert(ctx context.Context, w io.Writer, projectID string, tenantID string) error {
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)

	requestMetadata := &talentpb.RequestMetadata{
		Domain:    "www.example.com",
		SessionId: "example-session-id",
		UserId:    "example-user-id",
	}

	jobQuery := &talentpb.JobQuery{
		Query: "engineer",
	}

	client, err := talent.NewJobClient(ctx)
	if err != nil {
		return fmt.Errorf("creating JobClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.SearchJobsRequest{
		Parent:          parent,
		RequestMetadata: requestMetadata,
		JobQuery:        jobQuery,
	}

	it := client.SearchJobsForAlert(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("searching jobs for alert for tenant %q in project %q: %w", tenantID, projectID, err)
		}

		fmt.Fprintf(w, "Found job: %s (name: %s)\n", resp.GetJob().GetTitle(), resp.GetJob().GetName())
	}

	return nil
}

// [END jobs_v4beta1_jobservice_jobsforalert_search]