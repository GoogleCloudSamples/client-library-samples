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

// [START composer_v1_environments_userworkloadsconfigmap_create]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	composerpb "cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// createUserWorkloadsConfigMap creates a user workloads ConfigMap for an existing Cloud Composer environment.
func createUserWorkloadsConfigMap(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string, userWorkloadsConfigMapID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/environments/%s", projectID, locationID, environmentID)
	userWorkloadsConfigMap := &composerpb.UserWorkloadsConfigMap{
		Name: fmt.Sprintf("%s/userWorkloadsConfigMaps/%s", parent, userWorkloadsConfigMapID),
		Data: map[string]string{
			"key1": "value1",
			"key2": "value2",
		},
	}

	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	req := &composerpb.CreateUserWorkloadsConfigMapRequest{
		Parent:                 parent,
		UserWorkloadsConfigMap: userWorkloadsConfigMap,
	}

	resp, err := client.CreateUserWorkloadsConfigMap(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateUserWorkloadsConfigMap failed: %w", err)
	}

	fmt.Fprintf(w, "Created user workloads ConfigMap: %s\n", resp.GetName())
	return nil
}

// [END composer_v1_environments_userworkloadsconfigmap_create]