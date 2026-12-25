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

// [START artifactregistry_v1_artifactregistry_tags_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	artifactregistry "cloud.google.com/go/artifactregistry/apiv1"
	"cloud.google.com/go/artifactregistry/apiv1/artifactregistrypb"
	"google.golang.org/api/iterator"
)

// listTags lists tags for a specific package in an Artifact Registry repository.
func listTags(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, packageID string) error {
	client, err := artifactregistry.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/packages/%s", projectID, locationID, repositoryID, packageID)
	req := &artifactregistrypb.ListTagsRequest{
		Parent: parent,
	}

	it := client.ListTags(ctx, req)
	for {
		tag, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing tags for package %q in repository %q (project %q, location %q): %w", packageID, repositoryID, projectID, locationID, err)
		}
		fmt.Fprintf(w, "Tag: %s, Version: %s\n", tag.GetName(), tag.GetVersion())
	}

	return nil
}

// [END artifactregistry_v1_artifactregistry_tags_list]