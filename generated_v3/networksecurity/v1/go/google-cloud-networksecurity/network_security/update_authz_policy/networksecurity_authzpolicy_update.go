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

// [START networksecurity_v1_networksecurity_authzpolicy_update]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	"cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateAuthzPolicy updates an authorization policy.
func updateAuthzPolicy(ctx context.Context, w io.Writer, projectID string, locationID string, authzPolicyID string) error {
	authzPolicy := &networksecuritypb.AuthzPolicy{
		Name:        fmt.Sprintf("projects/%s/locations/%s/authzPolicies/%s", projectID, locationID, authzPolicyID),
		Description: "Updated description for authorization policy",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := networksecurity.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.UpdateAuthzPolicyRequest{
		AuthzPolicy: authzPolicy,
		UpdateMask:  updateMask,
	}

	op, err := client.UpdateAuthzPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateAuthzPolicy failed: %w", err)
	}

	response, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated authorization policy: %s\n", response.GetName())
	return nil
}

// [END networksecurity_v1_networksecurity_authzpolicy_update]