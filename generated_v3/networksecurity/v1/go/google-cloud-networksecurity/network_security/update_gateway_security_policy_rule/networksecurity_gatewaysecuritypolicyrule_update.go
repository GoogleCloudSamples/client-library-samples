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

// [START networksecurity_v1_networksecurity_gatewaysecuritypolicyrule_update]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	"cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateGatewaySecurityPolicyRule updates an existing gateway security policy rule.
func updateGatewaySecurityPolicyRule(ctx context.Context, w io.Writer, projectID string, locationID string, gatewaySecurityPolicyID string, ruleID string) error {
	ruleName := fmt.Sprintf("projects/%s/locations/%s/gatewaySecurityPolicies/%s/rules/%s", projectID, locationID, gatewaySecurityPolicyID, ruleID)

	gatewaySecurityPolicyRule := &networksecuritypb.GatewaySecurityPolicyRule{
		Name:        ruleName,
		Description: "Updated description for example gateway security policy rule",
	}

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := networksecurity.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.UpdateGatewaySecurityPolicyRuleRequest{
		UpdateMask:                updateMask,
		GatewaySecurityPolicyRule: gatewaySecurityPolicyRule,
	}

	op, err := client.UpdateGatewaySecurityPolicyRule(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateGatewaySecurityPolicyRule failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("operation failed: %w", err)
	}

	fmt.Fprintf(w, "Updated gateway security policy rule: %s\n", resp.GetName())
	return nil
}

// [END networksecurity_v1_networksecurity_gatewaysecuritypolicyrule_update]