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

// [START jobs_v4beta1_jobservice_job_create]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4beta1"
	talentpb "cloud.google.com/go/talent/apiv4beta1/talentpb"
)

// createJob creates a job for a tenant and company using the Cloud Talent Solution API.
func createJob(ctx context.Context, w io.Writer, projectID string, tenantID string, companyID string) error {
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)
	company := fmt.Sprintf("projects/%s/tenants/%s/companies/%s", projectID, tenantID, companyID)

	job := &talentpb.Job{
		Company:       company,
		RequisitionId: "job_req_101",
		Title:         "Software Engineer",
		Description:   "Design, develop, and maintain software applications.",
	}

	client, err := talent.NewJobClient(ctx)
	if err != nil {
		return fmt.Errorf("creating JobClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.CreateJobRequest{
		Parent: parent,
		Job:    job,
	}

	resp, err := client.CreateJob(ctx, req)
	if err != nil {
		return fmt.Errorf("creating job in project %q, tenant %q: %w", projectID, tenantID, err)
	}

	fmt.Fprintf(w, "Created job: %s\n", resp.GetName())
	return nil
}

// [END jobs_v4beta1_jobservice_job_create]