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

// [START discoveryengine_v1_identitymappingstoreservice_identitymappings_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
	"google.golang.org/api/iterator"
)

// listIdentityMappings lists identity mappings in the specified identity mapping store.
func listIdentityMappings(ctx context.Context, w io.Writer, projectID string, locationID string, identityMappingStoreID string) error {
	identityMappingStore := fmt.Sprintf("projects/%s/locations/%s/identityMappingStores/%s", projectID, locationID, identityMappingStoreID)

	client, err := discoveryengine.NewIdentityMappingStoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewIdentityMappingStoreClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListIdentityMappingsRequest{
		IdentityMappingStore: identityMappingStore,
	}

	count := 0
	it := client.ListIdentityMappings(ctx, req)
	for {
		resp, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("ListIdentityMappings iteration failed: %w", err)
		}
		count++
		fmt.Fprintf(w, "Identity mapping: %s\n", resp.GetExternalIdentity())
	}
	fmt.Fprintf(w, "Listed %d identity mappings in store %s\n", count, identityMappingStore)

	return nil
}

// [END discoveryengine_v1_identitymappingstoreservice_identitymappings_list]