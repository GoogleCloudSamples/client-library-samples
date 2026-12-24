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

// [START clouddeploy_v1_clouddeploy_jobruns_list]

import (
	"context"
	"fmt"
	"io"

	deploy "cloud.google.com/go/deploy/apiv1"
	deploypb "cloud.google.com/go/deploy/apiv1/deploypb"
	"google.golang.org/api/iterator"
)

// listJobRuns lists the job runs for a rollout in Google Cloud Deploy.
func listJobRuns(ctx context.Context, w io.Writer, projectID string, locationID string, deliveryPipelineID string, releaseID string, rolloutID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s/releases/%s/rollouts/%s", projectID, locationID, deliveryPipelineID, releaseID, rolloutID)

	client, err := deploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudDeployClient: %w", err)
	}
	defer client.Close()

	req := &deploypb.ListJobRunsRequest{
		Parent: parent,
	}

	it := client.ListJobRuns(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing job runs for rollout %q in project %q, location %q: %w", rolloutID, projectID, locationID, err)
		}
		fmt.Fprintf(w, "Job run: %s\n", resp.GetName())
	}

	return nil
}

// [END clouddeploy_v1_clouddeploy_jobruns_list]