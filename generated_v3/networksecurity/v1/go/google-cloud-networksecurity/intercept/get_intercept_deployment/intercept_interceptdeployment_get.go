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

// [START networksecurity_v1_intercept_interceptdeployment_get]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	"cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// getInterceptDeployment retrieves details of an existing Intercept Deployment.
func getInterceptDeployment(ctx context.Context, w io.Writer, projectID string, locationID string, interceptDeploymentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/interceptDeployments/%s", projectID, locationID, interceptDeploymentID)

	client, err := networksecurity.NewInterceptClient(ctx)
	if err != nil {
		return fmt.Errorf("NewInterceptClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.GetInterceptDeploymentRequest{
		Name: name,
	}

	resp, err := client.GetInterceptDeployment(ctx, req)
	if err != nil {
		return fmt.Errorf("GetInterceptDeployment failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved intercept deployment: %s\n", resp.GetName())
	return nil
}

// [END networksecurity_v1_intercept_interceptdeployment_get]