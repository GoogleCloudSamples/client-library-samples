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

// [START composer_v1_environments_userworkloadsconfigmap_update]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	orchestrationpb "cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// updateUserWorkloadsConfigMap updates an existing user workloads ConfigMap in Cloud Composer.
func updateUserWorkloadsConfigMap(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string, userWorkloadsConfigMapID string) error {
	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("composer.NewEnvironmentsClient: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/environments/%s/userWorkloadsConfigMaps/%s", projectID, locationID, environmentID, userWorkloadsConfigMapID)

	// Retrieve the existing ConfigMap because UpdateUserWorkloadsConfigMap replaces the resource.
	getReq := &orchestrationpb.GetUserWorkloadsConfigMapRequest{
		Name: name,
	}
	userWorkloadsConfigMap, err := client.GetUserWorkloadsConfigMap(ctx, getReq)
	if err != nil {
		return fmt.Errorf("client.GetUserWorkloadsConfigMap: %w", err)
	}

	if userWorkloadsConfigMap.GetData() == nil {
		userWorkloadsConfigMap.Data = make(map[string]string)
	}
	userWorkloadsConfigMap.Data["config_key"] = "updated_value"

	req := &orchestrationpb.UpdateUserWorkloadsConfigMapRequest{
		UserWorkloadsConfigMap: userWorkloadsConfigMap,
	}

	res, err := client.UpdateUserWorkloadsConfigMap(ctx, req)
	if err != nil {
		return fmt.Errorf("client.UpdateUserWorkloadsConfigMap: %w", err)
	}

	fmt.Fprintf(w, "Updated user workloads ConfigMap: %s\n", res.GetName())
	return nil
}

// [END composer_v1_environments_userworkloadsconfigmap_update]