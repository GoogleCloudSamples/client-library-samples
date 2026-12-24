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

// [START dataproc_v1_jobcontroller_submit_job]

import (
	"context"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/option"
)

// submitJob submits a job to an existing Dataproc cluster in a regional endpoint.
func submitJob(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	var opts []option.ClientOption
	if locationID != "" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dataproc.googleapis.com:443", locationID)))
	}

	client, err := dataproc.NewJobControllerClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewJobControllerClient failed: %w", err)
	}
	defer client.Close()

	queryList := &dataprocpb.QueryList{
		Queries: []string{"SHOW TABLES"},
	}
	sparkSqlJob := &dataprocpb.SparkSqlJob{
		Queries: &dataprocpb.SparkSqlJob_QueryList{
			QueryList: queryList,
		},
	}
	job := &dataprocpb.Job{
		Placement: &dataprocpb.JobPlacement{
			ClusterName: "example-cluster",
		},
		TypeJob: &dataprocpb.Job_SparkSqlJob{
			SparkSqlJob: sparkSqlJob,
		},
	}

	req := &dataprocpb.SubmitJobRequest{
		ProjectId: projectID,
		Region:    locationID,
		Job:       job,
	}

	resp, err := client.SubmitJob(ctx, req)
	if err != nil {
		return fmt.Errorf("SubmitJob failed: %w", err)
	}

	fmt.Fprintf(w, "Submitted job successfully: %s\n", resp.GetReference().GetJobId())
	return nil
}

// [END dataproc_v1_jobcontroller_submit_job]
