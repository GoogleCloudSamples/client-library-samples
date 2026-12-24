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

// [START storagetransfer_v1_storagetransferservice_resume_transfer_operation]

import (
	"context"
	"fmt"
	"io"

	storagetransfer "cloud.google.com/go/storagetransfer/apiv1"
	"cloud.google.com/go/storagetransfer/apiv1/storagetransferpb"
)

// resumeTransferOperation resumes a paused transfer operation.
func resumeTransferOperation(ctx context.Context, w io.Writer, transferOperationID string) error {
	name := fmt.Sprintf("transferOperations/%s", transferOperationID)

	client, err := storagetransfer.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Client: %w", err)
	}
	defer client.Close()

	req := &storagetransferpb.ResumeTransferOperationRequest{
		Name: name,
	}

	if err := client.ResumeTransferOperation(ctx, req); err != nil {
		return fmt.Errorf("resuming transfer operation %q: %w", transferOperationID, err)
	}

	fmt.Fprintf(w, "Resumed transfer operation: %s\n", name)
	return nil
}

// [END storagetransfer_v1_storagetransferservice_resume_transfer_operation]