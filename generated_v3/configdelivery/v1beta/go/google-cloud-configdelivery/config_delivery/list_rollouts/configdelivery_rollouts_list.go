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

// [START configdelivery_v1beta_configdelivery_rollouts_list]

import (
	"context"
	"fmt"
	"io"

	configdelivery "cloud.google.com/go/configdelivery/apiv1beta"
	configdeliverypb "cloud.google.com/go/configdelivery/apiv1beta/configdeliverypb"
	"google.golang.org/api/iterator"
)

// listRollouts lists rollouts for a given Fleet Package.
func listRollouts(ctx context.Context, w io.Writer, projectID string, locationID string, fleetPackageID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/fleetPackages/%s", projectID, locationID, fleetPackageID)

	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &configdeliverypb.ListRolloutsRequest{
		Parent: parent,
	}

	count := 0
	it := client.ListRollouts(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate rollouts: %w", err)
		}
		fmt.Fprintf(w, "Rollout: %s\n", resp.GetName())
		count++
	}
	fmt.Fprintf(w, "Listed %d rollout(s) for Fleet Package %s.\n", count, fleetPackageID)

	return nil
}

// [END configdelivery_v1beta_configdelivery_rollouts_list]
