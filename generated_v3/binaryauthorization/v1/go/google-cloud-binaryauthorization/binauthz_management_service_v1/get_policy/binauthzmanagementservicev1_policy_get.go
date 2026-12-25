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

// [START binaryauthorization_v1_binauthzmanagementservicev1_policy_get]

import (
	"context"
	"fmt"
	"io"

	binaryauthorization "cloud.google.com/go/binaryauthorization/apiv1"
	"cloud.google.com/go/binaryauthorization/apiv1/binaryauthorizationpb"
)

// getPolicy retrieves the Binary Authorization policy for a project.
func getPolicy(ctx context.Context, w io.Writer, projectID string) error {
	name := fmt.Sprintf("projects/%s/policy", projectID)

	client, err := binaryauthorization.NewBinauthzManagementClient(ctx)
	if err != nil {
		return fmt.Errorf("creating BinauthzManagementClient: %w", err)
	}
	defer client.Close()

	req := &binaryauthorizationpb.GetPolicyRequest{
		Name: name,
	}

	policy, err := client.GetPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("getting policy %q in project %q: %w", name, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved policy: %s\n", policy.GetName())

	return nil
}

// [END binaryauthorization_v1_binauthzmanagementservicev1_policy_get]