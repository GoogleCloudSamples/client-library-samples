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

// [START biglake_v1_icebergcatalogservice_icebergnamespace_update]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/apiv1"
	"cloud.google.com/go/biglake/apiv1/biglakepb"
)

// updateIcebergNamespace updates metadata properties of an Iceberg namespace.
func updateIcebergNamespace(ctx context.Context, w io.Writer, projectID string, catalogID string, namespaceID string) error {
	name := fmt.Sprintf("projects/%s/catalogs/%s/namespaces/%s", projectID, catalogID, namespaceID)
	icebergNamespaceUpdate := &biglakepb.IcebergNamespaceUpdate{
		Updates: map[string]string{
			"owner": "data-team",
		},
	}

	client, err := biglake.NewIcebergCatalogRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewIcebergCatalogRESTClient: %w", err)
	}
	defer client.Close()

	req := &biglakepb.UpdateIcebergNamespaceRequest{
		Name:                   name,
		IcebergNamespaceUpdate: icebergNamespaceUpdate,
	}

	resp, err := client.UpdateIcebergNamespace(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateIcebergNamespace (%s): %w", name, err)
	}

	fmt.Fprintf(w, "Updated Iceberg namespace: %s\nUpdated properties: %v\n", name, resp.GetUpdated())
	return nil
}

// [END biglake_v1_icebergcatalogservice_icebergnamespace_update]