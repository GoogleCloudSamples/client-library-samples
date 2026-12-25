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

// [START jobs_v4_jobservice_jobs_batchcreate]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4"
	talentpb "cloud.google.com/go/talent/apiv4/talentpb"
)

// batchCreateJobs creates multiple jobs in a tenant under a company.
func batchCreateJobs(ctx context.Context, w io.Writer, projectID string, tenantID string, companyID string) error {
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)
	companyName := fmt.Sprintf("projects/%s/tenants/%s/companies/%s", projectID, tenantID, companyID)

	jobs := []*talentpb.Job{
		{
			Company:       companyName,
			RequisitionId: "example-job-1",
			Title:         "Software Engineer",
			Description:   "Design, develop, and maintain software solutions.",
		},
		{
			Company:       companyName,
			RequisitionId: "example-job-2",
			Title:         "Data Engineer",
			Description:   "Build and scale data pipelines and analytics systems.",
		},
	}

	client, err := talent.NewJobClient(ctx)
	if err != nil {
		return fmt.Errorf("creating JobClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.BatchCreateJobsRequest{
		Parent: parent,
		Jobs:   jobs,
	}

	// BatchCreateJobs is a long-running operation.
	op, err := client.BatchCreateJobs(ctx, req)
	if err != nil {
		return fmt.Errorf("starting batch job creation for parent %q in project %q: %w", parent, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for batch job creation for parent %q in project %q: %w", parent, projectID, err)
	}

	fmt.Fprintf(w, "Batch create jobs completed successfully.\n")
	for _, result := range resp.GetJobResults() {
		if result.GetJob() != nil {
			fmt.Fprintf(w, "Created job: %s\n", result.GetJob().GetName())
		}
	}

	return nil
}

// [END jobs_v4_jobservice_jobs_batchcreate]