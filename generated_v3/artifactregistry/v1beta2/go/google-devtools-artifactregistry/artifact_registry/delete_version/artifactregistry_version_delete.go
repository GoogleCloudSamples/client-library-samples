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

// [START artifactregistry_v1beta2_artifactregistry_version_delete]

import (
	"context"
	"fmt"
	"io"

	artifactregistry "cloud.google.com/go/artifactregistry/apiv1beta2"
	artifactregistrypb "cloud.google.com/go/artifactregistry/apiv1beta2/artifactregistrypb"
)

// deleteVersion deletes a specific package version from an Artifact Registry repository.
func deleteVersion(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, packageID string, versionID string) error {
	client, err := artifactregistry.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Client: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/packages/%s/versions/%s", projectID, locationID, repositoryID, packageID, versionID)
	req := &artifactregistrypb.DeleteVersionRequest{
		Name: name,
	}

	op, err := client.DeleteVersion(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting version %q in package %q, repository %q, location %q, project %q: %w", versionID, packageID, repositoryID, locationID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for version %q deletion in package %q, repository %q, location %q, project %q: %w", versionID, packageID, repositoryID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted version: %s\n", name)

	return nil
}

// [END artifactregistry_v1beta2_artifactregistry_version_delete]