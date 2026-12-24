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

// [START storagebatchoperations_v1_storagebatchoperations_bucketoperation_get]

import (
	"context"
	"fmt"
	"io"

	storagebatchoperations "cloud.google.com/go/storagebatchoperations/apiv1"
	storagebatchoperationspb "cloud.google.com/go/storagebatchoperations/apiv1/storagebatchoperationspb"
)

// getBucketOperation retrieves details of a specific bucket operation.
func getBucketOperation(ctx context.Context, w io.Writer, projectID string, jobID string, locationID string, bucketOperationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/jobs/%s/bucketOperations/%s", projectID, locationID, jobID, bucketOperationID)

	client, err := storagebatchoperations.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &storagebatchoperationspb.GetBucketOperationRequest{
		Name: name,
	}

	bucketOperation, err := client.GetBucketOperation(ctx, req)
	if err != nil {
		return fmt.Errorf("GetBucketOperation: %w", err)
	}

	fmt.Fprintf(w, "Retrieved bucket operation: %s\n", bucketOperation.GetName())
	return nil
}

// [END storagebatchoperations_v1_storagebatchoperations_bucketoperation_get]