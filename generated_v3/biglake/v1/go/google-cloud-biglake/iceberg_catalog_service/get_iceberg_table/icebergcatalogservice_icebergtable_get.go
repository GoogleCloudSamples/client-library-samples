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

// [START biglake_v1_icebergcatalogservice_icebergtable_get]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/apiv1"
	"cloud.google.com/go/biglake/apiv1/biglakepb"
)

// getIcebergTable retrieves an Iceberg table from the catalog.
func getIcebergTable(ctx context.Context, w io.Writer, projectID string, catalogID string, namespaceID string, tableID string) error {
	name := fmt.Sprintf("projects/%s/catalogs/%s/namespaces/%s/tables/%s", projectID, catalogID, namespaceID, tableID)

	client, err := biglake.NewIcebergCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("NewIcebergCatalogClient: %w", err)
	}
	defer client.Close()

	req := &biglakepb.GetIcebergTableRequest{
		Name: name,
	}

	table, err := client.GetIcebergTable(ctx, req)
	if err != nil {
		return fmt.Errorf("GetIcebergTable: %w", err)
	}

	fmt.Fprintf(w, "Content-Type: %s\n", table.GetContentType())
	fmt.Fprintf(w, "Retrieved Iceberg table: %s\n", string(table.GetData()))

	return nil
}

// [END biglake_v1_icebergcatalogservice_icebergtable_get]
