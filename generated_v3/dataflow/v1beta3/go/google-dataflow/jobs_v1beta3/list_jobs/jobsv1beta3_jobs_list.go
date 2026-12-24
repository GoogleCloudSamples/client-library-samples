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

// [START dataflow_v1beta3_jobsv1beta3_jobs_list]

import (
	"context"
	"fmt"
	"io"

	dataflow "cloud.google.com/go/dataflow/apiv1beta3"
	"cloud.google.com/go/dataflow/apiv1beta3/dataflowpb"
	"google.golang.org/api/iterator"
)

// listJobs lists Dataflow jobs in a specified project and location.
func listJobs(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	client, err := dataflow.NewJobsV1Beta3Client(ctx)
	if err != nil {
		return fmt.Errorf("NewJobsV1Beta3Client failed: %w", err)
	}
	defer client.Close()

	req := &dataflowpb.ListJobsRequest{
		ProjectId: projectID,
		Location:  locationID,
	}

	it := client.ListJobs(ctx, req)
	for {
		job, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate jobs: %w", err)
		}
		fmt.Fprintf(w, "Job ID: %s, Name: %s, State: %s\n", job.GetId(), job.GetName(), job.GetCurrentState())
	}

	return nil
}

// [END dataflow_v1beta3_jobsv1beta3_jobs_list]