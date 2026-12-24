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

// [START dataflow_v1beta3_metricsv1beta3_jobexecutiondetails_get]

import (
	"context"
	"fmt"
	"io"

	dataflow "cloud.google.com/go/dataflow/apiv1beta3"
	"cloud.google.com/go/dataflow/apiv1beta3/dataflowpb"
	"google.golang.org/api/iterator"
)

// getJobExecutionDetails retrieves the execution details and stages of a Cloud Dataflow job.
func getJobExecutionDetails(ctx context.Context, w io.Writer, projectID string, locationID string, jobID string) error {
	client, err := dataflow.NewMetricsV1Beta3Client(ctx)
	if err != nil {
		return fmt.Errorf("NewMetricsV1Beta3Client: %w", err)
	}
	defer client.Close()

	req := &dataflowpb.GetJobExecutionDetailsRequest{
		ProjectId: projectID,
		Location:  locationID,
		JobId:     jobID,
	}

	it := client.GetJobExecutionDetails(ctx, req)
	stageCount := 0
	for {
		stage, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("it.Next: %w", err)
		}
		stageCount++
		fmt.Fprintf(w, "Stage: %s, State: %s\n", stage.GetStageId(), stage.GetState())
	}
	fmt.Fprintf(w, "Job ID: %s, Stages: %d\n", jobID, stageCount)

	return nil
}

// [END dataflow_v1beta3_metricsv1beta3_jobexecutiondetails_get]
