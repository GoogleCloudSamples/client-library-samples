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

// [START composer_v1_environments_userworkloadssecret_update]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	composerpb "cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// updateUserWorkloadsSecret updates an existing user workloads Secret in a Cloud Composer environment.
func updateUserWorkloadsSecret(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string, userWorkloadsSecretID string) error {
	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient failed: %w", err)
	}
	defer client.Close()

	// UpdateUserWorkloadsSecret performs a full replacement of the Secret.
	// Map values must contain base64-encoded strings.
	userWorkloadsSecret := &composerpb.UserWorkloadsSecret{
		Name: fmt.Sprintf("projects/%s/locations/%s/environments/%s/userWorkloadsSecrets/%s", projectID, locationID, environmentID, userWorkloadsSecretID),
		Data: map[string]string{
			"api_key": "ZXhhbXBsZS1hcGkta2V5LXZhbHVl",
		},
	}

	req := &composerpb.UpdateUserWorkloadsSecretRequest{
		UserWorkloadsSecret: userWorkloadsSecret,
	}

	resp, err := client.UpdateUserWorkloadsSecret(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateUserWorkloadsSecret failed: %w", err)
	}

	fmt.Fprintf(w, "Updated user workloads secret: %s\n", resp.GetName())
	return nil
}

// [END composer_v1_environments_userworkloadssecret_update]
