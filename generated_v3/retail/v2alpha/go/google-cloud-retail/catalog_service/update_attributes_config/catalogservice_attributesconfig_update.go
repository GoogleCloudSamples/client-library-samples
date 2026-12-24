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

// [START retail_v2alpha_catalogservice_attributesconfig_update]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	"cloud.google.com/go/retail/apiv2alpha/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateAttributesConfig updates the attributes configuration for a catalog.
func updateAttributesConfig(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string) error {
	attributesConfig := &retailpb.AttributesConfig{
		Name: fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/attributesConfig", projectID, locationID, catalogID),
		CatalogAttributes: map[string]*retailpb.CatalogAttribute{
			"attributes.material": {
				Key:                    "attributes.material",
				IndexableOption:        retailpb.CatalogAttribute_INDEXABLE_ENABLED,
				SearchableOption:       retailpb.CatalogAttribute_SEARCHABLE_ENABLED,
				DynamicFacetableOption: retailpb.CatalogAttribute_DYNAMIC_FACETABLE_ENABLED,
			},
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"catalog_attributes"},
	}

	client, err := retail.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating catalog client: %w", err)
	}
	defer client.Close()

	req := &retailpb.UpdateAttributesConfigRequest{
		AttributesConfig: attributesConfig,
		UpdateMask:       updateMask,
	}

	resp, err := client.UpdateAttributesConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("updating attributes config for catalog %q in location %q of project %q: %w", catalogID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated attributes config: %s\n", resp.GetName())

	return nil
}

// [END retail_v2alpha_catalogservice_attributesconfig_update]