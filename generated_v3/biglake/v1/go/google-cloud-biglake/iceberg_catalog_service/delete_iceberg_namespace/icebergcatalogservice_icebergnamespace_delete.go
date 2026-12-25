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

// [START biglake_v1_icebergcatalogservice_icebergnamespace_delete]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/apiv1"
	biglakepb "cloud.google.com/go/biglake/apiv1/biglakepb"
)

// deleteIcebergNamespace deletes an Iceberg namespace from a catalog.
func deleteIcebergNamespace(ctx context.Context, w io.Writer, projectID string, catalogID string, namespaceID string) error {
	name := fmt.Sprintf("projects/%s/catalogs/%s/namespaces/%s", projectID, catalogID, namespaceID)

	client, err := biglake.NewIcebergCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("NewIcebergCatalogClient: %w", err)
	}
	defer client.Close()

	req := &biglakepb.DeleteIcebergNamespaceRequest{
		Name: name,
	}

	if err := client.DeleteIcebergNamespace(ctx, req); err != nil {
		return fmt.Errorf("DeleteIcebergNamespace: %w", err)
	}

	fmt.Fprintf(w, "Deleted Iceberg namespace: %s\n", name)
	return nil
}

// [END biglake_v1_icebergcatalogservice_icebergnamespace_delete]