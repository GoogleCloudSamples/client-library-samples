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

// [START networksecurity_v1_networksecurity_clienttlspolicy_delete]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// deleteClientTlsPolicy deletes a Client TLS policy.
func deleteClientTlsPolicy(ctx context.Context, w io.Writer, projectID string, locationID string, clientTlsPolicyID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/clientTlsPolicies/%s", projectID, locationID, clientTlsPolicyID)

	client, err := networksecurity.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating networksecurity client: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.DeleteClientTlsPolicyRequest{
		Name: name,
	}

	op, err := client.DeleteClientTlsPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting client TLS policy %q in location %q and project %q: %w", clientTlsPolicyID, locationID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for client TLS policy %q deletion in location %q and project %q: %w", clientTlsPolicyID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted client TLS policy: %s\n", name)

	return nil
}

// [END networksecurity_v1_networksecurity_clienttlspolicy_delete]