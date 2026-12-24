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

// [START composer_v1_environments_environment_get]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	composerpb "cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// getEnvironment retrieves details for a Cloud Composer environment.
func getEnvironment(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string) error {
	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	req := &composerpb.GetEnvironmentRequest{
		Name: fmt.Sprintf("projects/%s/locations/%s/environments/%s", projectID, locationID, environmentID),
	}

	env, err := client.GetEnvironment(ctx, req)
	if err != nil {
		return fmt.Errorf("GetEnvironment failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved environment: %s\n", env.GetName())
	fmt.Fprintf(w, "State: %s\n", env.GetState())
	fmt.Fprintf(w, "Airflow URI: %s\n", env.GetConfig().GetAirflowUri())

	return nil
}

// [END composer_v1_environments_environment_get]