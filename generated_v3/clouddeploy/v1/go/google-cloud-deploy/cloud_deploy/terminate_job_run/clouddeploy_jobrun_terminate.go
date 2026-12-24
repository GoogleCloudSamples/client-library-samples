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

// [START clouddeploy_v1_clouddeploy_terminate_job_run]

import (
	"context"
	"fmt"
	"io"

	deploy "cloud.google.com/go/deploy/apiv1"
	deploypb "cloud.google.com/go/deploy/apiv1/deploypb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// terminateJobRun terminates an active job run for a rollout.
func terminateJobRun(ctx context.Context, w io.Writer, projectID string, locationID string, deliveryPipelineID string, releaseID string, rolloutID string, jobRunID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s/releases/%s/rollouts/%s/jobRuns/%s",
		projectID, locationID, deliveryPipelineID, releaseID, rolloutID, jobRunID)

	client, err := deploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Cloud Deploy client: %w", err)
	}
	defer client.Close()

	req := &deploypb.TerminateJobRunRequest{
		Name: name,
	}

	if _, err := client.TerminateJobRun(ctx, req); err != nil {
		// Job runs can only be terminated while in progress. If the job run has already
		// reached a terminal state (such as FAILED or SUCCEEDED), consider it completed.
		if status.Code(err) == codes.FailedPrecondition {
			fmt.Fprintf(w, "Job run already terminated or completed: %s\n", name)
			return nil
		}
		return fmt.Errorf("terminating job run %q in project %q, location %q: %w", jobRunID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Terminated job run: %s\n", name)
	return nil
}

// [END clouddeploy_v1_clouddeploy_terminate_job_run]