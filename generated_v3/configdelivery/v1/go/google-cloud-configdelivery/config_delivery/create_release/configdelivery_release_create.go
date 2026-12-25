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

// [START configdelivery_v1_configdelivery_release_create]

import (
	"context"
	"fmt"
	"io"

	configdelivery "cloud.google.com/go/configdelivery/apiv1"
	configdeliverypb "cloud.google.com/go/configdelivery/apiv1/configdeliverypb"
)

// createRelease creates a new Release in the specified ResourceBundle and waits for the operation to complete.
func createRelease(ctx context.Context, w io.Writer, releaseID string, projectID string, locationID string, resourceBundleID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/resourceBundles/%s", projectID, locationID, resourceBundleID)
	release := &configdeliverypb.Release{
		Name:      fmt.Sprintf("%s/releases/%s", parent, releaseID),
		Version:   "v1.0.0",
		Lifecycle: configdeliverypb.Release_DRAFT,
		Labels: map[string]string{
			"configdelivery-skip-creating-variant-resources": "false",
		},
	}

	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &configdeliverypb.CreateReleaseRequest{
		Parent:    parent,
		ReleaseId: releaseID,
		Release:   release,
	}

	op, err := client.CreateRelease(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateRelease failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created release: %s\n", resp.GetName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", resp.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "Lifecycle: %s\n", resp.GetLifecycle())
	fmt.Fprintf(w, "Version: %s\n", resp.GetVersion())
	return nil
}

// [END configdelivery_v1_configdelivery_release_create]