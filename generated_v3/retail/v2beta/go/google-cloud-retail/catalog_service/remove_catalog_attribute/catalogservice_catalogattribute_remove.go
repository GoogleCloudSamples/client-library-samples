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

// [START retail_v2beta_catalogservice_remove_catalog_attribute]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	"cloud.google.com/go/retail/apiv2beta/retailpb"
)

// removeCatalogAttribute removes a catalog attribute from the catalog's attributes configuration.
func removeCatalogAttribute(ctx context.Context, w io.Writer, locationID string, catalogID string, projectID string, key string) error {
	attributesConfig := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/attributesConfig", projectID, locationID, catalogID)

	client, err := retail.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CatalogClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.RemoveCatalogAttributeRequest{
		AttributesConfig: attributesConfig,
		Key:              key,
	}

	resp, err := client.RemoveCatalogAttribute(ctx, req)
	if err != nil {
		return fmt.Errorf("removing catalog attribute %q for catalog %q in location %q and project %q: %w", key, catalogID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Removed catalog attribute %q from: %s\n", key, resp.GetName())

	return nil
}

// [END retail_v2beta_catalogservice_remove_catalog_attribute]