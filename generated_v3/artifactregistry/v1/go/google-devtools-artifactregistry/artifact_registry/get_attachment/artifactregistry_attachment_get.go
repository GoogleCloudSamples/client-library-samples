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

// [START artifactregistry_v1_artifactregistry_attachment_get]

import (
	"context"
	"fmt"
	"io"

	artifactregistry "cloud.google.com/go/artifactregistry/apiv1"
	"cloud.google.com/go/artifactregistry/apiv1/artifactregistrypb"
)

// getAttachment retrieves an attachment from an Artifact Registry repository.
func getAttachment(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, attachmentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/attachments/%s", projectID, locationID, repositoryID, attachmentID)

	client, err := artifactregistry.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &artifactregistrypb.GetAttachmentRequest{
		Name: name,
	}

	attachment, err := client.GetAttachment(ctx, req)
	if err != nil {
		return fmt.Errorf("getting attachment %q in repository %q at location %q in project %q: %w", attachmentID, repositoryID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved attachment: %s\n", attachment.GetName())
	return nil
}

// [END artifactregistry_v1_artifactregistry_attachment_get]