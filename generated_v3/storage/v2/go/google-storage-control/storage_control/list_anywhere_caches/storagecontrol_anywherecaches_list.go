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

// [START storage_v2_storagecontrol_anywherecaches_list]

import (
	"context"
	"fmt"
	"io"

	control "cloud.google.com/go/storage/control/apiv2"
	controlpb "cloud.google.com/go/storage/control/apiv2/controlpb"
	"google.golang.org/api/iterator"
)

// listAnywhereCaches lists all Anywhere Cache instances configured for a bucket.
func listAnywhereCaches(ctx context.Context, w io.Writer, projectID string, bucketID string) error {
	// Storage Control API requires the project wildcard "_" in bucket resource paths.
	parent := fmt.Sprintf("projects/_/buckets/%s", bucketID)

	client, err := control.NewStorageControlClient(ctx)
	if err != nil {
		return fmt.Errorf("creating StorageControlClient: %w", err)
	}
	defer client.Close()

	req := &controlpb.ListAnywhereCachesRequest{
		Parent: parent,
	}

	it := client.ListAnywhereCaches(ctx, req)
	var count int
	for {
		cache, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing Anywhere Caches for bucket %q in project %q: %w", bucketID, projectID, err)
		}

		fmt.Fprintf(w, "Found Anywhere Cache: %s\n", cache.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintf(w, "No Anywhere Caches found for bucket %s\n", bucketID)
	}

	return nil
}

// [END storage_v2_storagecontrol_anywherecaches_list]