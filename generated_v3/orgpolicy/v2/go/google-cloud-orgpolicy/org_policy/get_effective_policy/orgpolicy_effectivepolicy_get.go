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

// [START orgpolicy_v2_orgpolicy_effectivepolicy_get]

import (
	"context"
	"fmt"
	"io"

	orgpolicy "cloud.google.com/go/orgpolicy/apiv2"
	"cloud.google.com/go/orgpolicy/apiv2/orgpolicypb"
)

// getEffectivePolicy retrieves the effective organization policy for a resource hierarchy.
func getEffectivePolicy(ctx context.Context, w io.Writer, projectID string, policyID string) error {
	name := fmt.Sprintf("projects/%s/policies/%s", projectID, policyID)

	client, err := orgpolicy.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating orgpolicy client: %w", err)
	}
	defer client.Close()

	req := &orgpolicypb.GetEffectivePolicyRequest{
		Name: name,
	}

	resp, err := client.GetEffectivePolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("getting effective policy %q in project %q: %w", policyID, projectID, err)
	}

	fmt.Fprintf(w, "Effective policy name: %s\n", resp.GetName())
	return nil
}

// [END orgpolicy_v2_orgpolicy_effectivepolicy_get]