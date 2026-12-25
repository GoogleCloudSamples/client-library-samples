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

// [START cloudtasks_v2beta2_cloudtasks_purge_queue]

import (
	"context"
	"fmt"
	"io"

	cloudtasks "cloud.google.com/go/cloudtasks/apiv2beta2"
	taskspb "cloud.google.com/go/cloudtasks/apiv2beta2/cloudtaskspb"
)

// purgeQueue purges all tasks from a Cloud Tasks queue.
func purgeQueue(ctx context.Context, w io.Writer, projectID string, locationID string, queueID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/queues/%s", projectID, locationID, queueID)

	client, err := cloudtasks.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &taskspb.PurgeQueueRequest{
		Name: name,
	}

	resp, err := client.PurgeQueue(ctx, req)
	if err != nil {
		return fmt.Errorf("purging queue %q in project %q and location %q: %w", queueID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Purged queue: %s\n", resp.GetName())
	return nil
}

// [END cloudtasks_v2beta2_cloudtasks_purge_queue]