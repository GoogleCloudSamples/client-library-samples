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

// [START composer_v1_environments_poll_airflow_command]

import (
	"context"
	"fmt"
	"io"
	"strconv"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	"cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// pollAirflowCommand polls an in-progress or completed Airflow CLI command execution.
func pollAirflowCommand(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string, executionID string, pod string, podNamespace string, nextLineNumber string) error {
	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	lineNum, err := strconv.ParseInt(nextLineNumber, 10, 32)
	if err != nil {
		return fmt.Errorf("strconv.ParseInt: %w", err)
	}

	environment := fmt.Sprintf("projects/%s/locations/%s/environments/%s", projectID, locationID, environmentID)

	req := &servicepb.PollAirflowCommandRequest{
		Environment:    environment,
		ExecutionId:    executionID,
		Pod:            pod,
		PodNamespace:   podNamespace,
		NextLineNumber: int32(lineNum),
	}

	resp, err := client.PollAirflowCommand(ctx, req)
	if err != nil {
		return fmt.Errorf("PollAirflowCommand: %w", err)
	}

	for _, line := range resp.GetOutput() {
		fmt.Fprintf(w, "[%d] %s\n", line.GetLineNumber(), line.GetContent())
	}

	if resp.GetOutputEnd() {
		fmt.Fprintf(w, "Command finished with exit code: %d\n", resp.GetExitInfo().GetExitCode())
	} else {
		fmt.Fprintln(w, "Command is still running.")
	}

	return nil
}

// [END composer_v1_environments_poll_airflow_command]
