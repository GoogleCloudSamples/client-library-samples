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

// [START artifactregistry_v1beta2_artifactregistry_tag_update]

import (
	"context"
	"fmt"
	"io"

	artifactregistry "cloud.google.com/go/artifactregistry/apiv1beta2"
	"cloud.google.com/go/artifactregistry/apiv1beta2/artifactregistrypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateTag updates an existing Artifact Registry tag to point to a new package version.
func updateTag(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, packageID string, tagID string) error {
	client, err := artifactregistry.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	targetVersion := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/packages/%s/versions/%s", projectID, locationID, repositoryID, packageID, "2.0.0")

	tag := &artifactregistrypb.Tag{
		Name:    fmt.Sprintf("projects/%s/locations/%s/repositories/%s/packages/%s/tags/%s", projectID, locationID, repositoryID, packageID, tagID),
		Version: targetVersion,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"version"},
	}

	req := &artifactregistrypb.UpdateTagRequest{
		Tag:        tag,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateTag(ctx, req)
	if err != nil {
		return fmt.Errorf("client.UpdateTag: %w", err)
	}

	fmt.Fprintf(w, "Updated tag: %s pointing to version: %s\n", resp.GetName(), resp.GetVersion())
	return nil
}

// [END artifactregistry_v1beta2_artifactregistry_tag_update]