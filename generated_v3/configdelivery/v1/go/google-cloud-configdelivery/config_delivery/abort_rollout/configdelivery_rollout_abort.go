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

// [START configdelivery_v1_configdelivery_abort_rollout]

import (
	"context"
	"fmt"
	"io"
	"time"

	configdelivery "cloud.google.com/go/configdelivery/apiv1"
	"cloud.google.com/go/configdelivery/apiv1/configdeliverypb"
)

// abortRollout stops an in-progress or suspended rollout for a FleetPackage.
func abortRollout(ctx context.Context, w io.Writer, projectID string, locationID string, fleetPackageID string, rolloutID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/fleetPackages/%s/rollouts/%s", projectID, locationID, fleetPackageID, rolloutID)

	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &configdeliverypb.AbortRolloutRequest{
		Name: name,
	}

	op, err := client.AbortRollout(ctx, req)
	if err != nil {
		return fmt.Errorf("AbortRollout failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Aborted rollout: %s\n", resp.GetName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", resp.GetCreateTime().AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Release: %s\n", resp.GetRelease())
	if info := resp.GetInfo(); info != nil {
		fmt.Fprintf(w, "State: %s\n", info.GetState().String())
	}
	return nil
}

// [END configdelivery_v1_configdelivery_abort_rollout]