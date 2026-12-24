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

// [START networksecurity_v1beta1_networksecurity_authorizationpolicies_list]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1beta1"
	"cloud.google.com/go/networksecurity/apiv1beta1/networksecuritypb"
	"google.golang.org/api/iterator"
)

// listAuthorizationPolicies lists authorization policies in a specified project and location.
func listAuthorizationPolicies(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := networksecurity.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating network security client: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.ListAuthorizationPoliciesRequest{
		Parent: parent,
	}

	it := client.ListAuthorizationPolicies(ctx, req)
	for {
		policy, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing authorization policies in project %q, location %q: %w", projectID, locationID, err)
		}

		fmt.Fprintf(w, "- Authorization Policy: %s\n", policy.GetName())
	}

	return nil
}

// [END networksecurity_v1beta1_networksecurity_authorizationpolicies_list]