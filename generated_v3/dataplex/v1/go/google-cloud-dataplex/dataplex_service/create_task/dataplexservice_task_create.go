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

// [START dataplex_v1_dataplexservice_task_create]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// createTask creates a Spark task in a Dataplex lake.
func createTask(ctx context.Context, w io.Writer, locationID string, lakeID string, taskID string, projectID string, serviceAccount string, outputLocation string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/lakes/%s", projectID, locationID, lakeID)

	sparkConfig := &dataplexpb.Task_SparkTaskConfig{
		Driver: &dataplexpb.Task_SparkTaskConfig_SqlScript{
			SqlScript: "SHOW TABLES;",
		},
	}

	task := &dataplexpb.Task{
		TriggerSpec: &dataplexpb.Task_TriggerSpec{
			Type: dataplexpb.Task_TriggerSpec_ON_DEMAND,
		},
		ExecutionSpec: &dataplexpb.Task_ExecutionSpec{
			ServiceAccount: serviceAccount,
			Args: map[string]string{
				"output_location": outputLocation,
			},
		},
		Config: &dataplexpb.Task_Spark{
			Spark: sparkConfig,
		},
	}

	client, err := dataplex.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.CreateTaskRequest{
		Parent: parent,
		TaskId: taskID,
		Task:   task,
	}

	op, err := client.CreateTask(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateTask failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created task: %s\n", resp.GetName())
	return nil
}

// [END dataplex_v1_dataplexservice_task_create]
