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

// [START clouddeploy_v1_clouddeploy_release_get]

import (
	"context"
	"fmt"
	"io"

	deploy "cloud.google.com/go/deploy/apiv1"
	"cloud.google.com/go/deploy/apiv1/deploypb"
)

// getRelease gets details of a single Cloud Deploy release.
func getRelease(ctx context.Context, w io.Writer, projectID string, locationID string, releaseID string, deliveryPipelineID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/deliveryPipelines/%s/releases/%s", projectID, locationID, deliveryPipelineID, releaseID)

	client, err := deploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudDeployClient: %w", err)
	}
	defer client.Close()

	req := &deploypb.GetReleaseRequest{
		Name: name,
	}

	release, err := client.GetRelease(ctx, req)
	if err != nil {
		return fmt.Errorf("getting release %q in project %q, location %q, delivery pipeline %q: %w", releaseID, projectID, locationID, deliveryPipelineID, err)
	}

	fmt.Fprintf(w, "Retrieved release: %s\n", release.GetName())
	return nil
}

// [END clouddeploy_v1_clouddeploy_release_get]