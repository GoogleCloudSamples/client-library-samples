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

// [START composer_v1_environments_environment_create]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	"cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// createEnvironment provisions a Cloud Composer environment.
func createEnvironment(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string, serviceAccount string) error {
	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient: %w", err)
	}
	defer client.Close()

	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	environment := &servicepb.Environment{
		Name: fmt.Sprintf("%s/environments/%s", parent, environmentID),
		Config: &servicepb.EnvironmentConfig{
			NodeConfig: &servicepb.NodeConfig{
				ServiceAccount: serviceAccount,
			},
		},
	}

	req := &servicepb.CreateEnvironmentRequest{
		Parent:      parent,
		Environment: environment,
	}

	op, err := client.CreateEnvironment(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateEnvironment: %w", err)
	}

	// Environment creation is a long-running operation.
	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Created environment: %s\n", resp.GetName())
	return nil
}

// [END composer_v1_environments_environment_create]