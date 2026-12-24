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

// [START networksecurity_v1_networksecurity_gatewaysecuritypolicy_delete]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// deleteGatewaySecurityPolicy deletes an existing GatewaySecurityPolicy resource.
func deleteGatewaySecurityPolicy(ctx context.Context, w io.Writer, projectID string, locationID string, gatewaySecurityPolicyID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/gatewaySecurityPolicies/%s", projectID, locationID, gatewaySecurityPolicyID)

	client, err := networksecurity.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.DeleteGatewaySecurityPolicyRequest{
		Name: name,
	}

	op, err := client.DeleteGatewaySecurityPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteGatewaySecurityPolicy failed: %w", err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted GatewaySecurityPolicy: %s\n", name)
	return nil
}

// [END networksecurity_v1_networksecurity_gatewaysecuritypolicy_delete]