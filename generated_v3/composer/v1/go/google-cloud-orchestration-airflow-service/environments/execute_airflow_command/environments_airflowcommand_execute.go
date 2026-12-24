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

// [START composer_v1_environments_execute_airflow_command]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	servicepb "cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// executeAirflowCommand executes an Airflow CLI command in a Cloud Composer environment.
func executeAirflowCommand(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string, command string) error {
	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	environmentResource := fmt.Sprintf("projects/%s/locations/%s/environments/%s", projectID, locationID, environmentID)

	req := &servicepb.ExecuteAirflowCommandRequest{
		Environment: environmentResource,
		Command:     command,
	}

	resp, err := client.ExecuteAirflowCommand(ctx, req)
	if err != nil {
		return fmt.Errorf("ExecuteAirflowCommand failed: %w", err)
	}

	fmt.Fprintf(w, "Execution ID: %s\n", resp.GetExecutionId())
	fmt.Fprintf(w, "Pod: %s\n", resp.GetPod())
	fmt.Fprintf(w, "Pod namespace: %s\n", resp.GetPodNamespace())
	if resp.GetError() != "" {
		fmt.Fprintf(w, "Execution error: %s\n", resp.GetError())
	}

	return nil
}

// [END composer_v1_environments_execute_airflow_command]
