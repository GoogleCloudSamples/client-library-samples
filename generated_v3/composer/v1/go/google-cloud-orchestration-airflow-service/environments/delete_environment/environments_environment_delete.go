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

// [START composer_v1_environments_environment_delete]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	composerpb "cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// deleteEnvironment deletes a Cloud Composer environment.
func deleteEnvironment(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string) error {
	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/environments/%s", projectID, locationID, environmentID)
	req := &composerpb.DeleteEnvironmentRequest{
		Name: name,
	}

	op, err := client.DeleteEnvironment(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteEnvironment failed: %w", err)
	}

	// Wait for the long-running operation to complete.
	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for DeleteEnvironment operation failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted environment: %s\n", name)
	return nil
}

// [END composer_v1_environments_environment_delete]