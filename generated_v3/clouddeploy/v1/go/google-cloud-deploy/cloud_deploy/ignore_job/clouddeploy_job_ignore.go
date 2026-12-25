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

// [START clouddeploy_v1_clouddeploy_ignore_job]

import (
	"context"
	"fmt"
	"io"

	clouddeploy "cloud.google.com/go/deploy/apiv1"
	deploypb "cloud.google.com/go/deploy/apiv1/deploypb"
)

// ignoreJob ignores a specified job in a rollout phase.
func ignoreJob(ctx context.Context, w io.Writer, projectID string, locationID string, deliveryPipelineID string, releaseID string, rolloutID string, phaseID string, jobID string) error {
	rollout := fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s/releases/%s/rollouts/%s", projectID, locationID, deliveryPipelineID, releaseID, rolloutID)

	client, err := clouddeploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCloudDeployClient failed: %v", err)
	}
	defer client.Close()

	req := &deploypb.IgnoreJobRequest{
		Rollout: rollout,
		PhaseId: phaseID,
		JobId:   jobID,
	}

	response, err := client.IgnoreJob(ctx, req)
	if err != nil {
		return fmt.Errorf("failed to ignore job: %w", err)
	}

	fmt.Fprintf(w, "Ignored job %s in phase %s for rollout %s: %v\n", jobID, phaseID, rollout, response)
	return nil
}

// [END clouddeploy_v1_clouddeploy_ignore_job]