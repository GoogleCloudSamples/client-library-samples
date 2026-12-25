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

// [START configdelivery_v1_configdelivery_release_get]

import (
	"context"
	"fmt"
	"io"
	"time"

	configdelivery "cloud.google.com/go/configdelivery/apiv1"
	configdeliverypb "cloud.google.com/go/configdelivery/apiv1/configdeliverypb"
)

// getRelease retrieves an existing release resource.
func getRelease(ctx context.Context, w io.Writer, projectID string, locationID string, resourceBundleID string, releaseID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/resourceBundles/%s/releases/%s", projectID, locationID, resourceBundleID, releaseID)

	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &configdeliverypb.GetReleaseRequest{
		Name: name,
	}

	resp, err := client.GetRelease(ctx, req)
	if err != nil {
		return fmt.Errorf("GetRelease failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved release: %s\n", resp.GetName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", resp.GetCreateTime().AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Lifecycle: %s\n", resp.GetLifecycle())
	fmt.Fprintf(w, "Version: %s\n", resp.GetVersion())
	return nil
}

// [END configdelivery_v1_configdelivery_release_get]