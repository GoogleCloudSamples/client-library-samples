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

// [START clouddeploy_v1_clouddeploy_release_create]

import (
	"context"
	"fmt"
	"io"
	"os"
	"strings"

	deploy "cloud.google.com/go/deploy/apiv1"
	deploypb "cloud.google.com/go/deploy/apiv1/deploypb"
)

// createRelease creates a Cloud Deploy release for a delivery pipeline.
func createRelease(ctx context.Context, w io.Writer, projectID string, releaseID string, deliveryPipelineID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s", projectID, locationID, deliveryPipelineID)

	skaffoldConfigURI := os.Getenv("SKAFFOLD_CONFIG_URI")
	if skaffoldConfigURI == "" {
		bucket := os.Getenv("BUCKET_NAME")
		if bucket == "" {
			bucket = os.Getenv("GCS_BUCKET")
		}
		if bucket == "" {
			bucket = fmt.Sprintf("%s-clouddeploy", projectID)
		}
		bucket = strings.TrimPrefix(bucket, "gs://")
		bucket = strings.TrimSuffix(bucket, "/")
		skaffoldConfigURI = fmt.Sprintf("gs://%s/skaffold.yaml", bucket)
	}

	release := &deploypb.Release{
		Description:        "Sample release for delivery pipeline",
		SkaffoldConfigUri:  skaffoldConfigURI,
		SkaffoldConfigPath: "skaffold.yaml",
	}

	client, err := deploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudDeploy client: %w", err)
	}
	defer client.Close()

	req := &deploypb.CreateReleaseRequest{
		Parent:    parent,
		ReleaseId: releaseID,
		Release:   release,
	}

	op, err := client.CreateRelease(ctx, req)
	if err != nil {
		return fmt.Errorf("creating release %q in delivery pipeline %q (project: %q, location: %q): %w", releaseID, deliveryPipelineID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for release %q creation in delivery pipeline %q (project: %q, location: %q): %w", releaseID, deliveryPipelineID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created release: %s\n", resp.GetName())

	return nil
}

// [END clouddeploy_v1_clouddeploy_release_create]