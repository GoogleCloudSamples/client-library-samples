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

// [START vmmigration_v1_vmmigration_imageimportjob_get]

import (
	"context"
	"fmt"
	"io"

	vmmigration "cloud.google.com/go/vmmigration/apiv1"
	vmmigrationpb "cloud.google.com/go/vmmigration/apiv1/vmmigrationpb"
)

// getImageImportJob retrieves details of an image import job.
func getImageImportJob(ctx context.Context, w io.Writer, projectID string, locationID string, imageImportID string, imageImportJobID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/imageImports/%s/imageImportJobs/%s", projectID, locationID, imageImportID, imageImportJobID)

	client, err := vmmigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating vmmigration client: %w", err)
	}
	defer client.Close()

	req := &vmmigrationpb.GetImageImportJobRequest{
		Name: name,
	}

	job, err := client.GetImageImportJob(ctx, req)
	if err != nil {
		return fmt.Errorf("getting image import job %q for image import %q in project %q (location %q): %w", imageImportJobID, imageImportID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Image Import Job: %s\n", job.GetName())
	fmt.Fprintf(w, "State: %s\n", job.GetState())

	return nil
}

// [END vmmigration_v1_vmmigration_imageimportjob_get]