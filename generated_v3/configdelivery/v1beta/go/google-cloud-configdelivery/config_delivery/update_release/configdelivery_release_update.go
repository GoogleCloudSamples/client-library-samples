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

// [START configdelivery_v1beta_configdelivery_release_update]

import (
	"context"
	"fmt"
	"io"
	"time"

	configdelivery "cloud.google.com/go/configdelivery/apiv1beta"
	configdeliverypb "cloud.google.com/go/configdelivery/apiv1beta/configdeliverypb"
	fieldmaskpb "google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateRelease updates the labels of an existing release in draft state.
func updateRelease(ctx context.Context, w io.Writer, projectID string, locationID string, resourceBundleID string, releaseID string) error {
	client, err := configdelivery.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"labels"},
	}

	release := &configdeliverypb.Release{
		Name: fmt.Sprintf("projects/%s/locations/%s/resourceBundles/%s/releases/%s", projectID, locationID, resourceBundleID, releaseID),
		Labels: map[string]string{
			"env": "staging",
			"configdelivery-skip-creating-variant-resources": "false",
		},
	}

	req := &configdeliverypb.UpdateReleaseRequest{
		UpdateMask: updateMask,
		Release:    release,
	}

	op, err := client.UpdateRelease(ctx, req)
	if err != nil {
		return fmt.Errorf("failed to update release: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("failed to wait for release update operation: %w", err)
	}

	fmt.Fprintf(w, "Updated release: %s\n", resp.GetName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", resp.GetCreateTime().AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Labels: %v\n", resp.GetLabels())
	fmt.Fprintf(w, "Lifecycle: %s\n", resp.GetLifecycle())
	fmt.Fprintf(w, "Version: %s\n", resp.GetVersion())
	return nil
}

// [END configdelivery_v1beta_configdelivery_release_update]
