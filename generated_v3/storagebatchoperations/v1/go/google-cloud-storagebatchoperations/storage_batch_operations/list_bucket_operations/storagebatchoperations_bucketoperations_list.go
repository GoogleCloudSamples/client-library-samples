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

// [START storagebatchoperations_v1_storagebatchoperations_bucketoperations_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	storagebatchoperations "cloud.google.com/go/storagebatchoperations/apiv1"
	storagebatchoperationspb "cloud.google.com/go/storagebatchoperations/apiv1/storagebatchoperationspb"
	"google.golang.org/api/iterator"
)

// listBucketOperations lists the bucket operations for a Storage Batch Operations job.
func listBucketOperations(ctx context.Context, w io.Writer, projectID string, jobID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/jobs/%s", projectID, locationID, jobID)

	client, err := storagebatchoperations.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("storagebatchoperations.NewClient: %w", err)
	}
	defer client.Close()

	req := &storagebatchoperationspb.ListBucketOperationsRequest{
		Parent: parent,
	}

	it := client.ListBucketOperations(ctx, req)
	count := 0
	for {
		op, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to retrieve next bucket operation: %w", err)
		}
		count++
		fmt.Fprintf(w, "Bucket operation: %s (state: %s)\n", op.GetName(), op.GetState())
	}
	fmt.Fprintf(w, "Listed %d bucket operation(s) for job %s\n", count, jobID)

	return nil
}

// [END storagebatchoperations_v1_storagebatchoperations_bucketoperations_list]