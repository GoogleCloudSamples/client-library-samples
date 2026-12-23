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

// [START cloudtasks_v2beta3_cloudtasks_tasks_batchcreate]

import (
	"context"
	"fmt"
	"io"

	cloudtasks "cloud.google.com/go/cloudtasks/apiv2beta3"
	taskspb "cloud.google.com/go/cloudtasks/apiv2beta3/cloudtaskspb"
)

// batchCreateTasks creates multiple tasks concurrently in a Cloud Tasks queue.
func batchCreateTasks(ctx context.Context, w io.Writer, projectID string, locationID string, queueID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/queues/%s", projectID, locationID, queueID)
	requests := []*taskspb.CreateTaskRequest{
		{
			Parent: parent,
			Task: &taskspb.Task{
				PayloadType: &taskspb.Task_HttpRequest{
					HttpRequest: &taskspb.HttpRequest{
						HttpMethod: taskspb.HttpMethod_POST,
						Url:        "https://example.com/taskhandler",
						Body:       []byte("First task payload"),
					},
				},
			},
		},
		{
			Parent: parent,
			Task: &taskspb.Task{
				PayloadType: &taskspb.Task_HttpRequest{
					HttpRequest: &taskspb.HttpRequest{
						HttpMethod: taskspb.HttpMethod_POST,
						Url:        "https://example.com/taskhandler",
						Body:       []byte("Second task payload"),
					},
				},
			},
		},
	}

	client, err := cloudtasks.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating cloudtasks client: %w", err)
	}
	defer client.Close()

	req := &taskspb.BatchCreateTasksRequest{
		Parent:   parent,
		Requests: requests,
	}

	op, err := client.BatchCreateTasks(ctx, req)
	if err != nil {
		return fmt.Errorf("starting batch create tasks operation in queue %q in location %q of project %q: %w", queueID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for batch create tasks operation in queue %q in location %q of project %q: %w", queueID, locationID, projectID, err)
	}

	for _, task := range resp.GetTasks() {
		fmt.Fprintf(w, "Created task: %s\n", task.GetName())
	}

	return nil
}

// [END cloudtasks_v2beta3_cloudtasks_tasks_batchcreate]