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

// [START composer_v1_environments_environment_update]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	composerpb "cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateEnvironment updates mutable attributes of an existing Cloud Composer environment.
func updateEnvironment(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/environments/%s", projectID, locationID, environmentID)

	environment := &composerpb.Environment{
		Labels: map[string]string{
			"env": "testing",
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"labels"},
	}

	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	req := &composerpb.UpdateEnvironmentRequest{
		Name:        name,
		Environment: environment,
		UpdateMask:  updateMask,
	}

	op, err := client.UpdateEnvironment(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateEnvironment failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated environment: %s\n", resp.GetName())

	return nil
}

// [END composer_v1_environments_environment_update]