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

// [START artifactregistry_v1_artifactregistry_dockerimage_get]

import (
	"context"
	"fmt"
	"io"

	artifactregistry "cloud.google.com/go/artifactregistry/apiv1"
	"cloud.google.com/go/artifactregistry/apiv1/artifactregistrypb"
)

// getDockerImage retrieves metadata for a specific Docker image in Artifact Registry.
func getDockerImage(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, dockerImageID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/dockerImages/%s", projectID, locationID, repositoryID, dockerImageID)

	client, err := artifactregistry.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &artifactregistrypb.GetDockerImageRequest{
		Name: name,
	}

	resp, err := client.GetDockerImage(ctx, req)
	if err != nil {
		return fmt.Errorf("getting Docker image %q in repository %q (project %q, location %q): %w", dockerImageID, repositoryID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Docker image name: %s\n", resp.GetName())
	fmt.Fprintf(w, "Image URI: %s\n", resp.GetUri())
	fmt.Fprintf(w, "Tags: %v\n", resp.GetTags())
	fmt.Fprintf(w, "Image size (bytes): %d\n", resp.GetImageSizeBytes())
	fmt.Fprintf(w, "Media type: %s\n", resp.GetMediaType())

	return nil
}

// [END artifactregistry_v1_artifactregistry_dockerimage_get]