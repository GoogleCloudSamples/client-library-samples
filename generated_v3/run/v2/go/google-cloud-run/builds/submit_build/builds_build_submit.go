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

// [START run_v2_builds_submit_build]

import (
	"context"
	"fmt"
	"io"

	run "cloud.google.com/go/run/apiv2"
	"cloud.google.com/go/run/apiv2/runpb"
)

// submitBuild submits a build request using the Cloud Run API.
func submitBuild(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	imageURI := fmt.Sprintf("%s-docker.pkg.dev/%s/example-repo/example-image:latest", locationID, projectID)
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	storageSource := &runpb.StorageSource{
		Bucket: fmt.Sprintf("%s-run-build-source", projectID),
		Object: "source.tar.gz",
	}
	dockerBuild := &runpb.SubmitBuildRequest_DockerBuild{}

	client, err := run.NewBuildsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBuildsClient failed: %w", err)
	}
	defer client.Close()

	req := &runpb.SubmitBuildRequest{
		Parent:   parent,
		ImageUri: imageURI,
		Source: &runpb.SubmitBuildRequest_StorageSource{
			StorageSource: storageSource,
		},
		BuildType: &runpb.SubmitBuildRequest_DockerBuild_{
			DockerBuild: dockerBuild,
		},
	}

	resp, err := client.SubmitBuild(ctx, req)
	if err != nil {
		return fmt.Errorf("SubmitBuild failed: %w", err)
	}

	fmt.Fprintf(w, "Build submitted. Operation: %s\n", resp.GetBuildOperation().GetName())
	return nil
}

// [END run_v2_builds_submit_build]
