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

// [START biglake_v1_icebergcatalogservice_check_iceberg_table_exists]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/apiv1"
	"cloud.google.com/go/biglake/apiv1/biglakepb"
)

// checkIcebergTableExists checks whether an Iceberg table exists.
func checkIcebergTableExists(ctx context.Context, w io.Writer, projectID string, catalogID string, namespaceID string, tableID string) error {
	name := fmt.Sprintf("projects/%s/catalogs/%s/namespaces/%s/tables/%s", projectID, catalogID, namespaceID, tableID)

	client, err := biglake.NewIcebergCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("biglake.NewIcebergCatalogClient: %w", err)
	}
	defer client.Close()

	req := &biglakepb.GetIcebergTableRequest{
		Name: name,
	}

	if err := client.CheckIcebergTableExists(ctx, req); err != nil {
		return fmt.Errorf("CheckIcebergTableExists: %w", err)
	}

	fmt.Fprintf(w, "Iceberg table exists: %s\n", name)
	return nil
}

// [END biglake_v1_icebergcatalogservice_check_iceberg_table_exists]