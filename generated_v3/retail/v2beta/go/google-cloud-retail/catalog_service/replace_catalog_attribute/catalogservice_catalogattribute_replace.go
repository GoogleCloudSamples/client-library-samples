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

// [START retail_v2beta_catalogservice_replace_catalog_attribute]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	"cloud.google.com/go/retail/apiv2beta/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// replaceCatalogAttribute replaces a catalog attribute in the specified catalog.
func replaceCatalogAttribute(ctx context.Context, w io.Writer, locationID string, catalogID string, projectID string) error {
	client, err := retail.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CatalogClient: %w", err)
	}
	defer client.Close()

	attributesConfig := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/attributesConfig", projectID, locationID, catalogID)
	catalogAttribute := &retailpb.CatalogAttribute{
		Key:               "attributes.sample_attribute",
		RetrievableOption: retailpb.CatalogAttribute_RETRIEVABLE_ENABLED,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"retrievable_option"},
	}

	req := &retailpb.ReplaceCatalogAttributeRequest{
		AttributesConfig: attributesConfig,
		CatalogAttribute: catalogAttribute,
		UpdateMask:       updateMask,
	}

	resp, err := client.ReplaceCatalogAttribute(ctx, req)
	if err != nil {
		return fmt.Errorf("replacing catalog attribute %q in catalog %q (project %q, location %q): %w", catalogAttribute.GetKey(), catalogID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Replaced catalog attribute in: %s\n", resp.GetName())

	return nil
}

// [END retail_v2beta_catalogservice_replace_catalog_attribute]