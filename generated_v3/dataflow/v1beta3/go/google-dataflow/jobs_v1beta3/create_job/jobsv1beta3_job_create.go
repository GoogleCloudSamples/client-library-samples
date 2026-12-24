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

// [START dataflow_v1beta3_jobsv1beta3_job_create]

import (
	"context"
	"fmt"
	"io"

	dataflow "cloud.google.com/go/dataflow/apiv1beta3"
	dataflowpb "cloud.google.com/go/dataflow/apiv1beta3/dataflowpb"
)

// createJob creates a batch Dataflow job in the specified project and location.
func createJob(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	// Dataflow exposes an HTTP/JSON REST API rather than gRPC.
	client, err := dataflow.NewJobsV1Beta3RESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewJobsV1Beta3RESTClient: %w", err)
	}
	defer client.Close()

	job := &dataflowpb.Job{
		ProjectId: projectID,
		Name:      "example-job",
		Type:      dataflowpb.JobType_JOB_TYPE_BATCH,
		Location:  locationID,
		Environment: &dataflowpb.Environment{
			WorkerRegion: locationID,
			WorkerPools: []*dataflowpb.WorkerPool{
				{
					Kind:           "harness",
					NumWorkers:     1,
					TeardownPolicy: dataflowpb.TeardownPolicy_TEARDOWN_ALWAYS,
				},
			},
		},
	}

	req := &dataflowpb.CreateJobRequest{
		ProjectId: projectID,
		Location:  locationID,
		Job:       job,
	}

	resp, err := client.CreateJob(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateJob: %w", err)
	}

	fmt.Fprintf(w, "Created job: %s (Name: %s, Location: %s, Type: %s)\n", resp.GetId(), resp.GetName(), resp.GetLocation(), resp.GetType())
	return nil
}

// [END dataflow_v1beta3_jobsv1beta3_job_create]