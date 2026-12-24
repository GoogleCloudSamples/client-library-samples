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

// [START storagetransfer_v1_storagetransferservice_run_transfer_job]

import (
	"context"
	"fmt"
	"io"

	storagetransfer "cloud.google.com/go/storagetransfer/apiv1"
	"cloud.google.com/go/storagetransfer/apiv1/storagetransferpb"
)

// runTransferJob runs an existing transfer job and waits for the operation to complete.
func runTransferJob(ctx context.Context, w io.Writer, projectID string, transferJobID string) error {
	jobName := fmt.Sprintf("transferJobs/%s", transferJobID)

	client, err := storagetransfer.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &storagetransferpb.RunTransferJobRequest{
		JobName:   jobName,
		ProjectId: projectID,
	}

	op, err := client.RunTransferJob(ctx, req)
	if err != nil {
		return fmt.Errorf("running transfer job %q in project %q: %w", jobName, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for transfer job %q in project %q: %w", jobName, projectID, err)
	}

	fmt.Fprintf(w, "Ran transfer job %s\n", jobName)
	return nil
}

// [END storagetransfer_v1_storagetransferservice_run_transfer_job]