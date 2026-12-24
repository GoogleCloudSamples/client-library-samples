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

// [START clouddeploy_v1_clouddeploy_rollout_create]

import (
	"context"
	"fmt"
	"io"

	deploy "cloud.google.com/go/deploy/apiv1"
	deploypb "cloud.google.com/go/deploy/apiv1/deploypb"
)

// Use the CreateRollout method.
func createRollout(ctx context.Context, w io.Writer, projectID string, rolloutID string, targetID string, releaseID string, deliveryPipelineID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s/releases/%s", projectID, locationID, deliveryPipelineID, releaseID)
	rollout := &deploypb.Rollout{
		TargetId:    targetID,
		Description: "Release rollout to target",
	}

	client, err := deploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudDeployClient: %w", err)
	}
	defer client.Close()

	req := &deploypb.CreateRolloutRequest{
		Parent:    parent,
		RolloutId: rolloutID,
		Rollout:   rollout,
	}

	op, err := client.CreateRollout(ctx, req)
	if err != nil {
		return fmt.Errorf("creating rollout %q in project %q, location %q: %w", rolloutID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for rollout %q in project %q, location %q: %w", rolloutID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created rollout: %s\n", resp.GetName())

	return nil
}

// [END clouddeploy_v1_clouddeploy_rollout_create]