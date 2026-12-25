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

// [START jobs_v4beta1_jobservice_jobs_list]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4beta1"
	"cloud.google.com/go/talent/apiv4beta1/talentpb"
	"google.golang.org/api/iterator"
)

// listJobs lists jobs that match the company filter within a tenant.
func listJobs(ctx context.Context, w io.Writer, projectID string, tenantID string, companyID string) error {
	filter := fmt.Sprintf(`companyName="projects/%s/tenants/%s/companies/%s"`, projectID, tenantID, companyID)
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)

	client, err := talent.NewJobClient(ctx)
	if err != nil {
		return fmt.Errorf("creating job client: %w", err)
	}
	defer client.Close()

	req := &talentpb.ListJobsRequest{
		Parent: parent,
		Filter: filter,
	}

	it := client.ListJobs(ctx, req)
	for {
		job, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing jobs for company %q in tenant %q in project %q: %w", companyID, tenantID, projectID, err)
		}
		fmt.Fprintf(w, "Job: %s (Title: %s)\n", job.GetName(), job.GetTitle())
	}

	return nil
}

// [END jobs_v4beta1_jobservice_jobs_list]