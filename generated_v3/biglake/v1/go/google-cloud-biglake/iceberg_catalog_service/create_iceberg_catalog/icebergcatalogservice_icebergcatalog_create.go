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

// [START biglake_v1_icebergcatalogservice_icebergcatalog_create]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/apiv1"
	"cloud.google.com/go/biglake/apiv1/biglakepb"
)

// createIcebergCatalog creates an Iceberg REST catalog in the specified project.
func createIcebergCatalog(ctx context.Context, w io.Writer, projectID string, icebergCatalogID string) error {
	icebergCatalog := &biglakepb.IcebergCatalog{
		CatalogType: biglakepb.IcebergCatalog_CATALOG_TYPE_GCS_BUCKET,
		Description: "Sample Iceberg REST Catalog",
	}
	parent := fmt.Sprintf("projects/%s", projectID)

	client, err := biglake.NewIcebergCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating IcebergCatalogClient: %w", err)
	}
	defer client.Close()

	req := &biglakepb.CreateIcebergCatalogRequest{
		Parent:           parent,
		IcebergCatalogId: icebergCatalogID,
		IcebergCatalog:   icebergCatalog,
	}

	resp, err := client.CreateIcebergCatalog(ctx, req)
	if err != nil {
		return fmt.Errorf("creating Iceberg catalog %q in project %q: %w", icebergCatalogID, projectID, err)
	}

	fmt.Fprintf(w, "Created Iceberg catalog: %s\n", resp.GetName())
	return nil
}

// [END biglake_v1_icebergcatalogservice_icebergcatalog_create]