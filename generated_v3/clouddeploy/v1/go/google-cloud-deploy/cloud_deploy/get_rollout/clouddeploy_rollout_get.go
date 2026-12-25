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

// [START clouddeploy_v1_clouddeploy_rollout_get]

import (
	"context"
	"fmt"
	"io"

	deploy "cloud.google.com/go/deploy/apiv1"
	deploypb "cloud.google.com/go/deploy/apiv1/deploypb"
)

// getRollout retrieves a Google Cloud Deploy rollout.
func getRollout(ctx context.Context, w io.Writer, projectID string, deliveryPipelineID string, locationID string, rolloutID string, releaseID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s/releases/%s/rollouts/%s", projectID, locationID, deliveryPipelineID, releaseID, rolloutID)

	client, err := deploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudDeployClient: %w", err)
	}
	defer client.Close()

	req := &deploypb.GetRolloutRequest{
		Name: name,
	}

	rollout, err := client.GetRollout(ctx, req)
	if err != nil {
		return fmt.Errorf("getting rollout %q in project %q, location %q: %w", rolloutID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Rollout: %s\nState: %s\n", rollout.GetName(), rollout.GetState())

	return nil
}

// [END clouddeploy_v1_clouddeploy_rollout_get]