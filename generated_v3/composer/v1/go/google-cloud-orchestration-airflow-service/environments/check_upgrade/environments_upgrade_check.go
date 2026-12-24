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

// [START composer_v1_environments_check_upgrade]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	composerpb "cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// Use the CheckUpgrade method.
func checkUpgrade(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string) error {
	environment := fmt.Sprintf("projects/%s/locations/%s/environments/%s", projectID, locationID, environmentID)

	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	req := &composerpb.CheckUpgradeRequest{
		Environment:  environment,
		ImageVersion: "composer-3-airflow-3",
	}

	op, err := client.CheckUpgrade(ctx, req)
	if err != nil {
		return fmt.Errorf("CheckUpgrade failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Upgrade check completed for image version: %s\n", resp.GetImageVersion())
	fmt.Fprintf(w, "Contains PyPI modules conflict: %v\n", resp.GetContainsPypiModulesConflict())
	fmt.Fprintf(w, "Build log URL: %s\n", resp.GetBuildLogUri())

	return nil
}

// [END composer_v1_environments_check_upgrade]