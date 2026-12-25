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

// [START jobs_v4beta1_jobservice_jobs_batchupdate]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4beta1"
	"cloud.google.com/go/talent/apiv4beta1/talentpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// batchUpdateJobs updates multiple existing jobs in a tenant using a batch operation.
func batchUpdateJobs(ctx context.Context, w io.Writer, projectID string, tenantID string, jobID string) error {
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)
	jobs := []*talentpb.Job{
		{
			Name:        fmt.Sprintf("%s/jobs/%s", parent, jobID),
			Description: "Updated job description",
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := talent.NewJobClient(ctx)
	if err != nil {
		return fmt.Errorf("creating JobClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.BatchUpdateJobsRequest{
		Parent:     parent,
		Jobs:       jobs,
		UpdateMask: updateMask,
	}

	op, err := client.BatchUpdateJobs(ctx, req)
	if err != nil {
		return fmt.Errorf("batch updating jobs for job %q in tenant %q and project %q: %w", jobID, tenantID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for batch update jobs for job %q in tenant %q and project %q: %w", jobID, tenantID, projectID, err)
	}

	for _, result := range resp.GetJobResults() {
		if result.GetJob() != nil {
			fmt.Fprintf(w, "Updated job: %s\n", result.GetJob().GetName())
		}
	}

	return nil
}

// [END jobs_v4beta1_jobservice_jobs_batchupdate]