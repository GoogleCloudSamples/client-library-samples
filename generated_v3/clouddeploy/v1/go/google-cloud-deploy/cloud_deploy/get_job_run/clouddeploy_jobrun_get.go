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

// [START clouddeploy_v1_clouddeploy_jobrun_get]

import (
	"context"
	"fmt"
	"io"

	deploy "cloud.google.com/go/deploy/apiv1"
	deploypb "cloud.google.com/go/deploy/apiv1/deploypb"
)

// getJobRun retrieves a specific job run for a rollout in Google Cloud Deploy.
func getJobRun(ctx context.Context, w io.Writer, projectID string, jobRunID string, deliveryPipelineID string, releaseID string, rolloutID string, locationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s/releases/%s/rollouts/%s/jobRuns/%s", projectID, locationID, deliveryPipelineID, releaseID, rolloutID, jobRunID)

	client, err := deploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudDeployClient: %w", err)
	}
	defer client.Close()

	req := &deploypb.GetJobRunRequest{
		Name: name,
	}

	jobRun, err := client.GetJobRun(ctx, req)
	if err != nil {
		return fmt.Errorf("getting job run %q in project %q, location %q: %w", jobRunID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved job run: %s\n", jobRun.GetName())
	fmt.Fprintf(w, "Job run state: %s\n", jobRun.GetState())

	return nil
}

// [END clouddeploy_v1_clouddeploy_jobrun_get]