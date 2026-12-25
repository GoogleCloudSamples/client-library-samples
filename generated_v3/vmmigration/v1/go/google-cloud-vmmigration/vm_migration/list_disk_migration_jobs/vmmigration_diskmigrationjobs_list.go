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

// [START vmmigration_v1_vmmigration_diskmigrationjobs_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	vmmigration "cloud.google.com/go/vmmigration/apiv1"
	"cloud.google.com/go/vmmigration/apiv1/vmmigrationpb"
	"google.golang.org/api/iterator"
)

// listDiskMigrationJobs lists the disk migration jobs associated with a source.
func listDiskMigrationJobs(ctx context.Context, w io.Writer, projectID string, locationID string, sourceID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/sources/%s", projectID, locationID, sourceID)

	client, err := vmmigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &vmmigrationpb.ListDiskMigrationJobsRequest{
		Parent: parent,
	}

	it := client.ListDiskMigrationJobs(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing disk migration jobs in source %q, location %q, project %q: %w", sourceID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Disk migration job: %s\n", resp.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintln(w, "No disk migration jobs found.")
	}

	return nil
}

// [END vmmigration_v1_vmmigration_diskmigrationjobs_list]