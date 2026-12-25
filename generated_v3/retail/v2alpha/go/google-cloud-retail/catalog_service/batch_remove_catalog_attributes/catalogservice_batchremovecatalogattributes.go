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

// [START retail_v2alpha_catalogservice_batch_remove_catalog_attributes]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// batchRemoveCatalogAttributes removes attributes from a catalog's attribute configuration.
func batchRemoveCatalogAttributes(ctx context.Context, w io.Writer, locationID string, catalogID string, projectID string) error {
	attributesConfig := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/attributesConfig", projectID, locationID, catalogID)
	attributeKeys := []string{"color", "size"}

	client, err := retail.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating catalog client: %w", err)
	}
	defer client.Close()

	req := &retailpb.BatchRemoveCatalogAttributesRequest{
		AttributesConfig: attributesConfig,
		AttributeKeys:    attributeKeys,
	}

	resp, err := client.BatchRemoveCatalogAttributes(ctx, req)
	if err != nil {
		return fmt.Errorf("removing catalog attributes from %q in project %q: %w", attributesConfig, projectID, err)
	}

	fmt.Fprintf(w, "Deleted catalog attributes: %v\n", resp.GetDeletedCatalogAttributes())
	fmt.Fprintf(w, "Reset catalog attributes: %v\n", resp.GetResetCatalogAttributes())

	return nil
}

// [END retail_v2alpha_catalogservice_batch_remove_catalog_attributes]