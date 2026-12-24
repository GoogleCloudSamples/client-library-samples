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

// [START discoveryengine_v1_identitymappingstoreservice_identitymappingstores_list]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	"cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
	"google.golang.org/api/iterator"
)

// listIdentityMappingStores lists identity mapping stores in a location.
func listIdentityMappingStores(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := discoveryengine.NewIdentityMappingStoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewIdentityMappingStoreClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListIdentityMappingStoresRequest{
		Parent: parent,
	}

	it := client.ListIdentityMappingStores(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate identity mapping stores: %w", err)
		}
		fmt.Fprintf(w, "Identity Mapping Store: %s\n", resp.GetName())
	}

	return nil
}

// [END discoveryengine_v1_identitymappingstoreservice_identitymappingstores_list]