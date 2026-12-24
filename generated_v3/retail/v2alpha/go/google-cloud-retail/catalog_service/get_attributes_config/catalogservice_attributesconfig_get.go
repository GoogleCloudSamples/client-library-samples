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

// [START retail_v2alpha_catalogservice_attributesconfig_get]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// getAttributesConfig retrieves the AttributesConfig for a catalog.
func getAttributesConfig(ctx context.Context, w io.Writer, locationID string, catalogID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/attributesConfig", projectID, locationID, catalogID)

	client, err := retail.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating catalog client: %w", err)
	}
	defer client.Close()

	req := &retailpb.GetAttributesConfigRequest{
		Name: name,
	}

	resp, err := client.GetAttributesConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("getting attributes config %q in catalog %q, location %q, project %q: %w", name, catalogID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Attributes config name: %s\n", resp.GetName())

	return nil
}

// [END retail_v2alpha_catalogservice_attributesconfig_get]