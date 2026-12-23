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

// [START jobs_v4beta1_jobservice_job_get]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4beta1"
	"cloud.google.com/go/talent/apiv4beta1/talentpb"
)

// getJob demonstrates how to retrieve an existing job by its resource name.
func getJob(ctx context.Context, w io.Writer, projectID string, tenantID string, jobID string) error {
	name := fmt.Sprintf("projects/%s/tenants/%s/jobs/%s", projectID, tenantID, jobID)

	client, err := talent.NewJobClient(ctx)
	if err != nil {
		return fmt.Errorf("creating JobClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.GetJobRequest{
		Name: name,
	}

	resp, err := client.GetJob(ctx, req)
	if err != nil {
		return fmt.Errorf("getting job %q for tenant %q in project %q: %w", jobID, tenantID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved job: %s\n", resp.GetName())
	fmt.Fprintf(w, "Job title: %s\n", resp.GetTitle())

	return nil
}

// [END jobs_v4beta1_jobservice_job_get]