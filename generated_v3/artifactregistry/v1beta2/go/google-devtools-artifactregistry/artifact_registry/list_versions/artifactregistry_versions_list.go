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

// [START artifactregistry_v1beta2_artifactregistry_versions_list]

import (
	"context"
	"fmt"
	"io"

	artifactregistry "cloud.google.com/go/artifactregistry/apiv1beta2"
	artifactregistrypb "cloud.google.com/go/artifactregistry/apiv1beta2/artifactregistrypb"
	"google.golang.org/api/iterator"
)

// listVersions lists all versions of a package in the specified repository.
func listVersions(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, packageID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/packages/%s", projectID, locationID, repositoryID, packageID)

	client, err := artifactregistry.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &artifactregistrypb.ListVersionsRequest{
		Parent: parent,
	}

	it := client.ListVersions(ctx, req)
	for {
		version, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing versions for package %q in repository %q in location %q in project %q: %w", packageID, repositoryID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Version: %s\n", version.GetName())
	}

	return nil
}

// [END artifactregistry_v1beta2_artifactregistry_versions_list]