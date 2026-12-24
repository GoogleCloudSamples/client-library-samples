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

// [START clouddeploy_v1_clouddeploy_rollback_target]

import (
	"context"
	"fmt"
	"io"

	clouddeploy "cloud.google.com/go/deploy/apiv1"
	deploypb "cloud.google.com/go/deploy/apiv1/deploypb"
)

// Use the RollbackTarget method.
func rollbackTarget(ctx context.Context, w io.Writer, projectID string, targetID string, rolloutID string, locationID string, deliveryPipelineID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s", projectID, locationID, deliveryPipelineID)

	client, err := clouddeploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCloudDeployClient failed: %w", err)
	}
	defer client.Close()

	req := &deploypb.RollbackTargetRequest{
		Name:      name,
		TargetId:  targetID,
		RolloutId: rolloutID,
	}

	resp, err := client.RollbackTarget(ctx, req)
	if err != nil {
		return fmt.Errorf("RollbackTarget failed: %w", err)
	}

	fmt.Fprintf(w, "Rollback rollout initiated: %s\n", resp.GetRollbackConfig().GetRollout().GetName())

	return nil
}

// [END clouddeploy_v1_clouddeploy_rollback_target]