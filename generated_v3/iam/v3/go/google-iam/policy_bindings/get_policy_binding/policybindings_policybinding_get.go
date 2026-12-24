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

// [START iam_v3_policybindings_policybinding_get]

import (
	"context"
	"fmt"
	"io"
	"time"

	iam "cloud.google.com/go/iam/apiv3"
	iampb "cloud.google.com/go/iam/apiv3/iampb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// getPolicyBinding retrieves an existing IAM policy binding by project, location, and binding ID.
func getPolicyBinding(ctx context.Context, w io.Writer, projectID string, locationID string, policyBindingID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/policyBindings/%s", projectID, locationID, policyBindingID)

	client, err := iam.NewPolicyBindingsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewPolicyBindingsClient failed for project %q, location %q, policy binding %q: %w", projectID, locationID, policyBindingID, err)
	}
	defer client.Close()

	req := &iampb.GetPolicyBindingRequest{
		Name: name,
	}

	// Retry briefly for transient availability or propagation without exceeding the 10/min GetPolicyBinding quota.
	var binding *iampb.PolicyBinding
	for attempt := 0; attempt < 3; attempt++ {
		binding, err = client.GetPolicyBinding(ctx, req)
		if err == nil {
			break
		}
		statusCode := status.Code(err)
		if (statusCode != codes.NotFound && statusCode != codes.Unavailable) || attempt == 2 {
			return fmt.Errorf("GetPolicyBinding failed for project %q, location %q, policy binding %q: %w", projectID, locationID, policyBindingID, err)
		}

		select {
		case <-ctx.Done():
			return fmt.Errorf("GetPolicyBinding canceled for project %q, location %q, policy binding %q: %w", projectID, locationID, policyBindingID, ctx.Err())
		case <-time.After(6 * time.Second):
		}
	}

	createDate := ""
	if ct := binding.GetCreateTime(); ct != nil {
		createDate = ct.AsTime().Format(time.RFC3339)
	}

	fmt.Fprintf(w, "Creation Date: %s\n", createDate)
	fmt.Fprintf(w, "Display Name: %s\n", binding.GetDisplayName())
	fmt.Fprintf(w, "Policy: %s\n", binding.GetPolicy())
	fmt.Fprintf(w, "Policy Kind: %s\n", binding.GetPolicyKind().String())
	fmt.Fprintf(w, "Resource ID: %s\n", binding.GetName())
	return nil
}

// [END iam_v3_policybindings_policybinding_get]
