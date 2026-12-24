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

// [START discoveryengine_v1beta_identitymappingstoreservice_import_identity_mappings]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	"cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
)

// importIdentityMappings imports identity mapping entries into an identity mapping store.
func importIdentityMappings(ctx context.Context, w io.Writer, projectID string, locationID string, identityMappingStoreID string) error {
	identityMappingStore := fmt.Sprintf("projects/%s/locations/%s/identityMappingStores/%s", projectID, locationID, identityMappingStoreID)
	inlineSource := &discoveryenginepb.ImportIdentityMappingsRequest_InlineSource{
		IdentityMappingEntries: []*discoveryenginepb.IdentityMappingEntry{
			{
				ExternalIdentity: "example-user@example.com",
				IdentityProviderId: &discoveryenginepb.IdentityMappingEntry_UserId{
					UserId: "example-user@example.com",
				},
			},
		},
	}

	client, err := discoveryengine.NewIdentityMappingStoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewIdentityMappingStoreClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ImportIdentityMappingsRequest{
		IdentityMappingStore: identityMappingStore,
		Source: &discoveryenginepb.ImportIdentityMappingsRequest_InlineSource_{
			InlineSource: inlineSource,
		},
	}

	op, err := client.ImportIdentityMappings(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportIdentityMappings failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Successfully imported identity mappings: %v\n", resp)
	return nil
}

// [END discoveryengine_v1beta_identitymappingstoreservice_import_identity_mappings]