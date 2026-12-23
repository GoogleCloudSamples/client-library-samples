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

// [START vmmigration_v1_vmmigration_imageimportjob_cancel]

import (
	"context"
	"fmt"
	"io"
	"strings"

	vmmigration "cloud.google.com/go/vmmigration/apiv1"
	"cloud.google.com/go/vmmigration/apiv1/vmmigrationpb"
)

// cancelImageImportJob cancels a running or pending image import job.
func cancelImageImportJob(ctx context.Context, w io.Writer, projectID string, locationID string, imageImportID string, imageImportJobID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/imageImports/%s/imageImportJobs/%s", projectID, locationID, imageImportID, imageImportJobID)

	client, err := vmmigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating vmmigration client in project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &vmmigrationpb.CancelImageImportJobRequest{
		Name: name,
	}

	op, err := client.CancelImageImportJob(ctx, req)
	if err != nil {
		return fmt.Errorf("canceling image import job %q in project %q: %w", imageImportJobID, projectID, err)
	}

	if _, err := op.Wait(ctx); err != nil {
		// Handle SDK issue where the operation response unmarshaling expects ImageImportJob instead of CancelImageImportJobResponse.
		if !op.Done() || !strings.Contains(err.Error(), "mismatched message type") {
			return fmt.Errorf("waiting for image import job %q cancellation in project %q: %w", imageImportJobID, projectID, err)
		}
	}

	fmt.Fprintf(w, "Canceled image import job: %s\n", name)

	return nil
}

// [END vmmigration_v1_vmmigration_imageimportjob_cancel]