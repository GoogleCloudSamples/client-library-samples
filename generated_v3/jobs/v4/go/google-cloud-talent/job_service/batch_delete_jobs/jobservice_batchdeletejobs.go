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

// [START jobs_v4_jobservice_jobs_batchdelete]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4"
	talentpb "cloud.google.com/go/talent/apiv4/talentpb"
)

// Use the BatchDeleteJobs method.
func batchDeleteJobs(ctx context.Context, w io.Writer, projectID string, tenantID string, jobID string) error {
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)
	names := []string{fmt.Sprintf("projects/%s/tenants/%s/jobs/%s", projectID, tenantID, jobID)}

	client, err := talent.NewJobClient(ctx)
	if err != nil {
		return fmt.Errorf("creating JobClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.BatchDeleteJobsRequest{
		Parent: parent,
		Names:  names,
	}

	op, err := client.BatchDeleteJobs(ctx, req)
	if err != nil {
		return fmt.Errorf("batch deleting jobs for job %q in project %q: %w", jobID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for batch delete jobs operation for job %q in project %q: %w", jobID, projectID, err)
	}

	fmt.Fprintf(w, "Batch deleted jobs successfully: %v\n", resp)

	return nil
}

// [END jobs_v4_jobservice_jobs_batchdelete]