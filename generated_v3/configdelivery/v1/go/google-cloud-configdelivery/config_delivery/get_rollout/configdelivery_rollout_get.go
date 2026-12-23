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

// [START configdelivery_v1_configdelivery_rollout_get]

import (
	"context"
	"fmt"
	"io"

	configdelivery "cloud.google.com/go/configdelivery/apiv1"
	configdeliverypb "cloud.google.com/go/configdelivery/apiv1/configdeliverypb"
)

// getRollout retrieves a rollout by its resource name.
func getRollout(ctx context.Context, w io.Writer, projectID string, locationID string, fleetPackageID string, rolloutID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/fleetPackages/%s/rollouts/%s", projectID, locationID, fleetPackageID, rolloutID)

	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &configdeliverypb.GetRolloutRequest{
		Name: name,
	}

	rollout, err := client.GetRollout(ctx, req)
	if err != nil {
		return fmt.Errorf("GetRollout failed for %s: %w", name, err)
	}

	fmt.Fprintf(w, "Resource ID: %s\n", rollout.GetName())
	if rollout.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", rollout.GetCreateTime().AsTime().Format("2006-01-02T15:04:05Z07:00"))
	}
	if rollout.GetRelease() != "" {
		fmt.Fprintf(w, "Release: %s\n", rollout.GetRelease())
	}
	if rollout.GetInfo() != nil {
		fmt.Fprintf(w, "State: %s\n", rollout.GetInfo().GetState().String())
	}

	return nil
}

// [END configdelivery_v1_configdelivery_rollout_get]