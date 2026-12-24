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

// [START jobs_v4_jobservice_jobsforalert_search]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4"
	"cloud.google.com/go/talent/apiv4/talentpb"
)

// searchJobsForAlert searches for jobs under a tenant matching alert criteria.
func searchJobsForAlert(ctx context.Context, w io.Writer, projectID string, tenantID string) error {
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)
	requestMetadata := &talentpb.RequestMetadata{
		Domain:    "jobs.talent.com",
		SessionId: "session123",
		UserId:    "user123",
	}

	client, err := talent.NewJobClient(ctx)
	if err != nil {
		return fmt.Errorf("creating job client: %w", err)
	}
	defer client.Close()

	req := &talentpb.SearchJobsRequest{
		Parent:          parent,
		RequestMetadata: requestMetadata,
	}

	resp, err := client.SearchJobsForAlert(ctx, req)
	if err != nil {
		return fmt.Errorf("searching jobs for alert in tenant %q in project %q: %w", tenantID, projectID, err)
	}

	fmt.Fprintf(w, "Found %d matching jobs for alert.\n", len(resp.GetMatchingJobs()))
	for _, matchingJob := range resp.GetMatchingJobs() {
		fmt.Fprintf(w, "Job: %s\n", matchingJob.GetJob().GetName())
	}

	return nil
}

// [END jobs_v4_jobservice_jobsforalert_search]