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

// [START biglake_v1_icebergcatalogservice_icebergtable_update]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/apiv1"
	biglakepb "cloud.google.com/go/biglake/apiv1/biglakepb"
	httpbodypb "google.golang.org/genproto/googleapis/api/httpbody"
)

// updateIcebergTable updates an Iceberg table using the IcebergCatalogService.
func updateIcebergTable(ctx context.Context, w io.Writer, projectID string, catalogID string, namespaceID string, tableID string) error {
	name := fmt.Sprintf("projects/%s/catalogs/%s/namespaces/%s/tables/%s", projectID, catalogID, namespaceID, tableID)
	// Commit updates adhere to the Iceberg REST catalog specification.
	httpBody := &httpbodypb.HttpBody{
		ContentType: "application/json",
		Data: []byte(`{
			"requirements": [],
			"updates": [
				{
					"action": "set-properties",
					"updates": {
						"example-property": "example-value"
					}
				}
			]
		}`),
	}

	client, err := biglake.NewIcebergCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("NewIcebergCatalogClient failed: %w", err)
	}
	defer client.Close()

	req := &biglakepb.UpdateIcebergTableRequest{
		Name:     name,
		HttpBody: httpBody,
	}

	resp, err := client.UpdateIcebergTable(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateIcebergTable failed: %w", err)
	}

	fmt.Fprintf(w, "Updated table %s; response payload size: %d bytes\n", name, len(resp.GetData()))
	return nil
}

// [END biglake_v1_icebergcatalogservice_icebergtable_update]