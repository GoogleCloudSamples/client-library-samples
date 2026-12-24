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

// [START memorystore_v1beta_memorystore_tokenauthuser_get]

import (
	"context"
	"fmt"
	"io"

	memorystore "cloud.google.com/go/memorystore/apiv1beta"
	"cloud.google.com/go/memorystore/apiv1beta/memorystorepb"
)

// getTokenAuthUser retrieves details of a token auth user in a Memorystore instance.
func getTokenAuthUser(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string, tokenAuthUserID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s/tokenAuthUsers/%s", projectID, locationID, instanceID, tokenAuthUserID)

	client, err := memorystore.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating memorystore client: %w", err)
	}
	defer client.Close()

	req := &memorystorepb.GetTokenAuthUserRequest{
		Name: name,
	}

	user, err := client.GetTokenAuthUser(ctx, req)
	if err != nil {
		return fmt.Errorf("getting token auth user %q for instance %q in location %q and project %q: %w", tokenAuthUserID, instanceID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved token auth user: %s\n", user.GetName())
	return nil
}

// [END memorystore_v1beta_memorystore_tokenauthuser_get]