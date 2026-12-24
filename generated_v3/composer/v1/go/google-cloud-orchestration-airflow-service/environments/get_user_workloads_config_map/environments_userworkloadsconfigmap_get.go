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

// [START composer_v1_environments_userworkloadsconfigmap_get]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	"cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// getUserWorkloadsConfigMap retrieves a user workloads ConfigMap from a Cloud Composer environment.
func getUserWorkloadsConfigMap(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string, userWorkloadsConfigMapID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/environments/%s/userWorkloadsConfigMaps/%s", projectID, locationID, environmentID, userWorkloadsConfigMapID)

	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	req := &servicepb.GetUserWorkloadsConfigMapRequest{
		Name: name,
	}

	configMap, err := client.GetUserWorkloadsConfigMap(ctx, req)
	if err != nil {
		return fmt.Errorf("GetUserWorkloadsConfigMap failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved user workloads ConfigMap: %s\n", configMap.GetName())

	return nil
}

// [END composer_v1_environments_userworkloadsconfigmap_get]