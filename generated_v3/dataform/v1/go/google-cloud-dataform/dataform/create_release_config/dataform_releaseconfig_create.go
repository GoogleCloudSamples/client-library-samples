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

// [START dataform_v1_dataform_releaseconfig_create]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1"
	"cloud.google.com/go/dataform/apiv1/dataformpb"
)

// createReleaseConfig creates a new release configuration in a Dataform repository.
func createReleaseConfig(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, releaseConfigID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s", projectID, locationID, repositoryID)
	releaseConfig := &dataformpb.ReleaseConfig{
		GitCommitish: "main",
	}

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating dataform client: %w", err)
	}
	defer client.Close()

	req := &dataformpb.CreateReleaseConfigRequest{
		Parent:          parent,
		ReleaseConfig:   releaseConfig,
		ReleaseConfigId: releaseConfigID,
	}

	resp, err := client.CreateReleaseConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("creating release config %q in repository %q (project %q, location %q): %w", releaseConfigID, repositoryID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created release config: %s\n", resp.GetName())
	return nil
}

// [END dataform_v1_dataform_releaseconfig_create]