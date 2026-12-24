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

// [START dataflow_v1beta3_jobsv1beta3_snapshot_job]

import (
	"context"
	"fmt"
	"io"
	"time"

	dataflow "cloud.google.com/go/dataflow/apiv1beta3"
	dataflowpb "cloud.google.com/go/dataflow/apiv1beta3/dataflowpb"
	"google.golang.org/protobuf/types/known/durationpb"
)

// snapshotJob creates a snapshot for a running Cloud Dataflow streaming job.
func snapshotJob(ctx context.Context, w io.Writer, projectID string, locationID string, jobID string) error {
	client, err := dataflow.NewJobsV1Beta3Client(ctx)
	if err != nil {
		return fmt.Errorf("NewJobsV1Beta3Client failed: %w", err)
	}
	defer client.Close()

	req := &dataflowpb.SnapshotJobRequest{
		ProjectId:   projectID,
		JobId:       jobID,
		Location:    locationID,
		Description: "Snapshot created for backup",
		Ttl:         durationpb.New(24 * time.Hour),
	}

	snapshot, err := client.SnapshotJob(ctx, req)
	if err != nil {
		return fmt.Errorf("SnapshotJob: %w", err)
	}

	fmt.Fprintf(w, "Snapshot created: %s (Source Job: %s)\n", snapshot.GetId(), snapshot.GetSourceJobId())

	return nil
}

// [END dataflow_v1beta3_jobsv1beta3_snapshot_job]