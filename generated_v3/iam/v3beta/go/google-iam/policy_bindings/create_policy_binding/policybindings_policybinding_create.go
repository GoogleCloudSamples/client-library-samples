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

// [START iam_v3beta_policybindings_policybinding_create]

import (
	"context"
	"fmt"
	"io"

	iam "cloud.google.com/go/iam/apiv3beta"
	iampb "cloud.google.com/go/iam/apiv3beta/iampb"
)

// createPolicyBinding creates a policy binding for a project.
func createPolicyBinding(ctx context.Context, w io.Writer, projectID string, locationID string, policyBindingID string, accessPolicyID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	policy := fmt.Sprintf("projects/%s/locations/%s/accessPolicies/%s", projectID, locationID, accessPolicyID)
	policyBinding := &iampb.PolicyBinding{
		DisplayName: "Example Policy Binding",
		Target: &iampb.PolicyBinding_Target{
			Target: &iampb.PolicyBinding_Target_Resource{
				Resource: fmt.Sprintf("//cloudresourcemanager.googleapis.com/projects/%s", projectID),
			},
		},
		PolicyKind: iampb.PolicyBinding_ACCESS,
		Policy:     policy,
	}

	client, err := iam.NewPolicyBindingsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewPolicyBindingsRESTClient: %w", err)
	}
	defer client.Close()

	req := &iampb.CreatePolicyBindingRequest{
		Parent:          parent,
		PolicyBindingId: policyBindingID,
		PolicyBinding:   policyBinding,
	}

	op, err := client.CreatePolicyBinding(ctx, req)
	if err != nil {
		return fmt.Errorf("CreatePolicyBinding: %w", err)
	}

	response, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Created policy binding: %s\n", response.GetName())
	fmt.Fprintf(w, "Display Name: %s\n", response.GetDisplayName())
	fmt.Fprintf(w, "Create Time: %s\n", response.GetCreateTime().AsTime())
	fmt.Fprintf(w, "Policy: %s\n", response.GetPolicy())
	return nil
}

// [END iam_v3beta_policybindings_policybinding_create]