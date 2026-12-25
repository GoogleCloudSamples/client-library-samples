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

// [START storagetransfer_v1_storagetransferservice_transferjob_get]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/storagetransfer/apiv1"
	"cloud.google.com/go/storagetransfer/apiv1/storagetransferpb"
)

// getTransferJob retrieves the details of an existing transfer job.
func getTransferJob(ctx context.Context, w io.Writer, projectID string, transferJobID string) error {
	jobName := fmt.Sprintf("transferJobs/%s", transferJobID)

	client, err := storagetransfer.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Client: %w", err)
	}
	defer client.Close()

	req := &storagetransferpb.GetTransferJobRequest{
		JobName:   jobName,
		ProjectId: projectID,
	}

	job, err := client.GetTransferJob(ctx, req)
	if err != nil {
		return fmt.Errorf("getting transfer job %q in project %q: %w", transferJobID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved transfer job: %s\n", job.GetName())
	fmt.Fprintf(w, "Status: %s\n", job.GetStatus())
	fmt.Fprintf(w, "Description: %s\n", job.GetDescription())

	return nil
}

// [END storagetransfer_v1_storagetransferservice_transferjob_get]