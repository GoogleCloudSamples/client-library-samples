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

// [START biglake_v1_icebergcatalogservice_icebergnamespaces_list]

import (
	"context"
	"fmt"
	"io"
	"strings"

	biglake "cloud.google.com/go/biglake/apiv1"
	biglakepb "cloud.google.com/go/biglake/apiv1/biglakepb"
	"google.golang.org/api/iterator"
)

// listIcebergNamespaces lists all Iceberg namespaces in a given catalog.
func listIcebergNamespaces(ctx context.Context, w io.Writer, projectID string, catalogID string) error {
	apiParent := fmt.Sprintf("projects/%s/catalogs/%s", projectID, catalogID)

	client, err := biglake.NewIcebergCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("NewIcebergCatalogClient failed: %w", err)
	}
	defer client.Close()

	req := &biglakepb.ListIcebergNamespacesRequest{
		ApiParent: apiParent,
	}

	it := client.ListIcebergNamespaces(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListIcebergNamespaces iteration failed: %w", err)
		}

		var parts []string
		for _, v := range resp.GetValues() {
			parts = append(parts, v.GetStringValue())
		}
		fmt.Fprintf(w, "Namespace: %s\n", strings.Join(parts, "."))
	}

	return nil
}

// [END biglake_v1_icebergcatalogservice_icebergnamespaces_list]