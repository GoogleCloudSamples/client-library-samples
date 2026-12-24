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

// [START dataproc_v1_jobcontroller_jobs_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listJobs lists Dataproc jobs in a specified project and region.
func listJobs(ctx context.Context, w io.Writer, projectID string, region string) error {
	var opts []option.ClientOption
	if region != "" && region != "global" {
		// Dataproc API requires a regional endpoint for regions other than global.
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dataproc.googleapis.com:443", region)))
	}
	client, err := dataproc.NewJobControllerClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewJobControllerClient failed: %w", err)
	}
	defer client.Close()

	req := &dataprocpb.ListJobsRequest{
		ProjectId: projectID,
		Region:    region,
	}

	it := client.ListJobs(ctx, req)
	for {
		job, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate jobs: %w", err)
		}

		fmt.Fprintf(w, "Job ID: %s, State: %s\n", job.GetReference().GetJobId(), job.GetStatus().GetState())
	}

	return nil
}

// [END dataproc_v1_jobcontroller_jobs_list]
