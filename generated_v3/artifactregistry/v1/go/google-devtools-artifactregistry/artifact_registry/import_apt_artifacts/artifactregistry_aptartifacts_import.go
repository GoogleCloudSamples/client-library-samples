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

// [START artifactregistry_v1_artifactregistry_import_apt_artifacts]

import (
	"context"
	"fmt"
	"io"

	artifactregistry "cloud.google.com/go/artifactregistry/apiv1"
	"cloud.google.com/go/artifactregistry/apiv1/artifactregistrypb"
)

// importAptArtifacts imports APT package binaries from Cloud Storage into an Artifact Registry repository.
func importAptArtifacts(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, gcsURI string) error {
	gcsSource := &artifactregistrypb.ImportAptArtifactsGcsSource{
		Uris: []string{
			gcsURI,
		},
		UseWildcards: false,
	}

	client, err := artifactregistry.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s", projectID, locationID, repositoryID)
	req := &artifactregistrypb.ImportAptArtifactsRequest{
		Parent: parent,
		Source: &artifactregistrypb.ImportAptArtifactsRequest_GcsSource{
			GcsSource: gcsSource,
		},
	}

	op, err := client.ImportAptArtifacts(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportAptArtifacts failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	if len(resp.GetErrors()) > 0 {
		return fmt.Errorf("ImportAptArtifacts reported %d error(s): %v", len(resp.GetErrors()), resp.GetErrors()[0].GetError())
	}

	fmt.Fprintf(w, "Imported %d APT package(s).\n", len(resp.GetAptArtifacts()))
	for _, artifact := range resp.GetAptArtifacts() {
		fmt.Fprintf(w, "Imported artifact: %s\n", artifact.GetName())
	}

	return nil
}

// [END artifactregistry_v1_artifactregistry_import_apt_artifacts]
