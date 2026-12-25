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

// [START cloudtasks_v2beta2_cloudtasks_acknowledge_task]

import (
	"context"
	"fmt"
	"io"
	"time"

	cloudtasks "cloud.google.com/go/cloudtasks/apiv2beta2"
	taskspb "cloud.google.com/go/cloudtasks/apiv2beta2/cloudtaskspb"
	"google.golang.org/protobuf/types/known/timestamppb"
)

// acknowledgeTask acknowledges a leased pull task in a Cloud Tasks queue.
func acknowledgeTask(ctx context.Context, w io.Writer, projectID string, locationID string, queueID string, taskID string, scheduleTime string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/queues/%s/tasks/%s", projectID, locationID, queueID, taskID)

	client, err := cloudtasks.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	parsedTime, err := time.Parse(time.RFC3339Nano, scheduleTime)
	if err != nil {
		return fmt.Errorf("time.Parse failed: %w", err)
	}

	req := &taskspb.AcknowledgeTaskRequest{
		Name:         name,
		ScheduleTime: timestamppb.New(parsedTime),
	}

	if err := client.AcknowledgeTask(ctx, req); err != nil {
		return fmt.Errorf("AcknowledgeTask failed: %w", err)
	}

	fmt.Fprintf(w, "Acknowledged task: %s\n", name)
	return nil
}

// [END cloudtasks_v2beta2_cloudtasks_acknowledge_task]