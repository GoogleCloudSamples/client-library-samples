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

// [START retail_v2_catalogservice_catalogs_list]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
	"google.golang.org/api/iterator"
)

// listCatalogs lists the retail catalogs in a project and location.
func listCatalogs(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := retail.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CatalogClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.ListCatalogsRequest{
		Parent: parent,
	}

	it := client.ListCatalogs(ctx, req)
	for {
		catalog, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing catalogs in project %q, location %q: %w", projectID, locationID, err)
		}
		fmt.Fprintf(w, "Catalog: %s (Display Name: %s)\n", catalog.GetName(), catalog.GetDisplayName())
	}

	return nil
}

// [END retail_v2_catalogservice_catalogs_list]