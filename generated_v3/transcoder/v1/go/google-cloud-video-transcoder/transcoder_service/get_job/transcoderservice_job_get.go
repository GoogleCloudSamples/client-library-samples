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

// [START transcoder_v1_transcoderservice_job_get]

import (
	"context"
	"fmt"
	"io"

	transcoder "cloud.google.com/go/video/transcoder/apiv1"
	transcoderpb "cloud.google.com/go/video/transcoder/apiv1/transcoderpb"
)

// getJob gets details of an existing transcoding job.
func getJob(ctx context.Context, w io.Writer, projectID string, locationID string, jobID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/jobs/%s", projectID, locationID, jobID)

	client, err := transcoder.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &transcoderpb.GetJobRequest{
		Name: name,
	}

	job, err := client.GetJob(ctx, req)
	if err != nil {
		return fmt.Errorf("getting job %q in location %q and project %q: %w", jobID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Job: %s\nState: %v\n", job.GetName(), job.GetState())
	return nil
}

// [END transcoder_v1_transcoderservice_job_get]