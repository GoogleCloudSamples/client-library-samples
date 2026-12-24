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

// [START configdelivery_v1_configdelivery_fleetpackages_list]

import (
	"context"
	"fmt"
	"io"
	"time"

	configdelivery "cloud.google.com/go/configdelivery/apiv1"
	configdeliverypb "cloud.google.com/go/configdelivery/apiv1/configdeliverypb"
	"google.golang.org/api/iterator"
)

// listFleetPackages lists fleet packages in a project and location.
func listFleetPackages(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &configdeliverypb.ListFleetPackagesRequest{
		Parent: parent,
	}

	it := client.ListFleetPackages(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate fleet packages: %w", err)
		}
		createTime := ""
		if ct := resp.GetCreateTime(); ct != nil {
			createTime = ct.AsTime().Format(time.RFC3339)
		}
		fmt.Fprintf(w, "Fleet Package: %s, Create Time: %s, State: %s\n", resp.GetName(), createTime, resp.GetState().String())
	}

	return nil
}

// [END configdelivery_v1_configdelivery_fleetpackages_list]