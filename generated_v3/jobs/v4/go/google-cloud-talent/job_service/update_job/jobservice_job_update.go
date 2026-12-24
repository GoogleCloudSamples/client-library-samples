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

// [START jobs_v4_jobservice_job_update]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4"
	"cloud.google.com/go/talent/apiv4/talentpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateJob updates the description of an existing job.
func updateJob(ctx context.Context, w io.Writer, projectID string, tenantID string, jobID string) error {
	job := &talentpb.Job{
		Name:        fmt.Sprintf("projects/%s/tenants/%s/jobs/%s", projectID, tenantID, jobID),
		Description: "Updated description for the job.",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := talent.NewJobClient(ctx)
	if err != nil {
		return fmt.Errorf("creating JobClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.UpdateJobRequest{
		Job:        job,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateJob(ctx, req)
	if err != nil {
		return fmt.Errorf("updating job %q for tenant %q in project %q: %w", jobID, tenantID, projectID, err)
	}

	fmt.Fprintf(w, "Updated job: %s\n", resp.GetName())

	return nil
}

// [END jobs_v4_jobservice_job_update]