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

// [START artifactregistry_v1beta2_artifactregistry_projectsettings_get]

import (
	"context"
	"fmt"
	"io"

	artifactregistry "cloud.google.com/go/artifactregistry/apiv1beta2"
	artifactregistrypb "cloud.google.com/go/artifactregistry/apiv1beta2/artifactregistrypb"
)

// getProjectSettings retrieves the Artifact Registry project settings for the specified project.
func getProjectSettings(ctx context.Context, w io.Writer, projectID string) error {
	name := fmt.Sprintf("projects/%s/projectSettings", projectID)

	client, err := artifactregistry.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &artifactregistrypb.GetProjectSettingsRequest{
		Name: name,
	}

	resp, err := client.GetProjectSettings(ctx, req)
	if err != nil {
		return fmt.Errorf("getting project settings %q in project %q: %w", name, projectID, err)
	}

	fmt.Fprintf(w, "Project settings: %s\n", resp.GetName())
	fmt.Fprintf(w, "Legacy redirection state: %s\n", resp.GetLegacyRedirectionState())

	return nil
}

// [END artifactregistry_v1beta2_artifactregistry_projectsettings_get]