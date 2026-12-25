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

// [START artifactregistry_v1beta2_artifactregistry_tag_create]

import (
	"context"
	"fmt"
	"io"

	artifactregistry "cloud.google.com/go/artifactregistry/apiv1beta2"
	artifactregistrypb "cloud.google.com/go/artifactregistry/apiv1beta2/artifactregistrypb"
)

// Create a tag for an Artifact Registry package version.
func createTag(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, packageID string, tagID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/packages/%s", projectID, locationID, repositoryID, packageID)

	client, err := artifactregistry.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	it := client.ListVersions(ctx, &artifactregistrypb.ListVersionsRequest{
		Parent:   parent,
		PageSize: 1,
	})
	ver, err := it.Next()
	if err != nil {
		return fmt.Errorf("ListVersions failed: %w", err)
	}

	tag := &artifactregistrypb.Tag{
		Version: ver.GetName(),
	}

	req := &artifactregistrypb.CreateTagRequest{
		Parent: parent,
		TagId:  tagID,
		Tag:    tag,
	}

	createdTag, err := client.CreateTag(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateTag failed: %w", err)
	}

	fmt.Fprintf(w, "Created tag: %s\n", createdTag.GetName())
	return nil
}

// [END artifactregistry_v1beta2_artifactregistry_tag_create]