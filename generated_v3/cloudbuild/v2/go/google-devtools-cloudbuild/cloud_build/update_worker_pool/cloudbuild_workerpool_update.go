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

// [START cloudbuild_v2_cloudbuild_workerpool_update]

import (
	"context"
	"fmt"
	"io"

	cloudbuild "cloud.google.com/go/cloudbuild/apiv1/v2"
	cloudbuildpb "cloud.google.com/go/cloudbuild/apiv1/v2/cloudbuildpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// Use the UpdateWorkerPool method.
func updateWorkerPool(ctx context.Context, w io.Writer, projectID string, locationID string, workerPoolID string) error {
	workerPoolName := fmt.Sprintf("projects/%s/locations/%s/workerPools/%s", projectID, locationID, workerPoolID)

	workerPool := &cloudbuildpb.WorkerPool{
		Name:        workerPoolName,
		DisplayName: "Updated Worker Pool",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := cloudbuild.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Client: %w", err)
	}
	defer client.Close()

	req := &cloudbuildpb.UpdateWorkerPoolRequest{
		WorkerPool: workerPool,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateWorkerPool(ctx, req)
	if err != nil {
		return fmt.Errorf("updating worker pool %q in location %q project %q: %w", workerPoolID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for worker pool %q update in location %q project %q: %w", workerPoolID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated worker pool: %s\n", resp.GetName())

	return nil
}

// [END cloudbuild_v2_cloudbuild_workerpool_update]