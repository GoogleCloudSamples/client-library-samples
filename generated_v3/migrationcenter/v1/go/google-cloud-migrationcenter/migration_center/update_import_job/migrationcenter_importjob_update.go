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

// [START migrationcenter_v1_migrationcenter_importjob_update]

import (
	"context"
	"fmt"
	"io"
	"os"

	migrationcenter "cloud.google.com/go/migrationcenter/apiv1"
	migrationcenterpb "cloud.google.com/go/migrationcenter/apiv1/migrationcenterpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateImportJob updates an existing import job in Migration Center.
func updateImportJob(ctx context.Context, w io.Writer) error {
	projectID := os.Getenv("GOOGLE_CLOUD_PROJECT")
	if projectID == "" {
		projectID = os.Getenv("PROJECT_ID")
	}
	if projectID == "" {
		projectID = "example-project-id"
	}

	location := os.Getenv("LOCATION_ID")
	if location == "" {
		location = os.Getenv("LOCATION")
	}
	if location == "" {
		location = "us-central1"
	}

	importJobID := os.Getenv("IMPORT_JOB_ID")
	if importJobID == "" {
		importJobID = os.Getenv("IMPORT_JOB")
	}
	if importJobID == "" {
		importJobID = "example-import-job-id"
	}

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}
	importJob := &migrationcenterpb.ImportJob{
		Name:        fmt.Sprintf("projects/%s/locations/%s/importJobs/%s", projectID, location, importJobID),
		DisplayName: "Updated Import Job",
	}

	client, err := migrationcenter.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("migrationcenter.NewClient: %w", err)
	}
	defer client.Close()

	req := &migrationcenterpb.UpdateImportJobRequest{
		UpdateMask: updateMask,
		ImportJob:  importJob,
	}

	op, err := client.UpdateImportJob(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateImportJob: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Updated import job: %s\n", resp.GetName())

	return nil
}

// [END migrationcenter_v1_migrationcenter_importjob_update]