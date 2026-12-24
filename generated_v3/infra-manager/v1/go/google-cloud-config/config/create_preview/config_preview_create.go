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

// [START infra-manager_v1_config_preview_create]

import (
	"context"
	"fmt"
	"io"

	config "cloud.google.com/go/config/apiv1"
	"cloud.google.com/go/config/apiv1/configpb"
)

// createPreview creates a preview of infrastructure changes using Cloud Storage input.
func createPreview(ctx context.Context, w io.Writer, projectID string, locationID string, previewID string, serviceAccountID string, gcsInputURI string) error {
	client, err := config.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	gcsSource := &configpb.TerraformBlueprint_GcsSource{
		GcsSource: gcsInputURI,
	}
	blueprint := &configpb.TerraformBlueprint{
		Source: gcsSource,
	}
	preview := &configpb.Preview{
		ServiceAccount: fmt.Sprintf("projects/%s/serviceAccounts/%s", projectID, serviceAccountID),
		Blueprint: &configpb.Preview_TerraformBlueprint{
			TerraformBlueprint: blueprint,
		},
	}

	req := &configpb.CreatePreviewRequest{
		Parent:    parent,
		PreviewId: previewID,
		Preview:   preview,
	}

	op, err := client.CreatePreview(ctx, req)
	if err != nil {
		return fmt.Errorf("creating preview %q in project %q, location %q: %w", previewID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for preview %q in project %q, location %q to complete: %w", previewID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created preview: %s\n", resp.GetName())
	return nil
}

// [END infra-manager_v1_config_preview_create]