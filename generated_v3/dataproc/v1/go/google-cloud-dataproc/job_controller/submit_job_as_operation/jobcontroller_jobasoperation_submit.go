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

// [START dataproc_v1_jobcontroller_submit_job_as_operation]

import (
	"context"
	"fmt"
	"io"

	dataproc "cloud.google.com/go/dataproc/v2/apiv1"
	"cloud.google.com/go/dataproc/v2/apiv1/dataprocpb"
	"google.golang.org/api/option"
)

// submitJobAsOperation submits a job to a Dataproc cluster as a long-running operation.
func submitJobAsOperation(ctx context.Context, w io.Writer, projectID string, region string, clusterName string) error {
	var opts []option.ClientOption
	if region != "" && region != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dataproc.googleapis.com:443", region)))
	}
	client, err := dataproc.NewJobControllerClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewJobControllerClient: %w", err)
	}
	defer client.Close()

	job := &dataprocpb.Job{
		Placement: &dataprocpb.JobPlacement{
			ClusterName: clusterName,
		},
		TypeJob: &dataprocpb.Job_SparkSqlJob{
			SparkSqlJob: &dataprocpb.SparkSqlJob{
				Queries: &dataprocpb.SparkSqlJob_QueryList{
					QueryList: &dataprocpb.QueryList{
						Queries: []string{"SHOW TABLES;"},
					},
				},
			},
		},
	}

	req := &dataprocpb.SubmitJobRequest{
		ProjectId: projectID,
		Region:    region,
		Job:       job,
	}

	op, err := client.SubmitJobAsOperation(ctx, req)
	if err != nil {
		return fmt.Errorf("SubmitJobAsOperation: %w", err)
	}

	response, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Job completed with state: %v, ID: %s\n", response.GetStatus().GetState(), response.GetReference().GetJobId())
	return nil
}

// [END dataproc_v1_jobcontroller_submit_job_as_operation]