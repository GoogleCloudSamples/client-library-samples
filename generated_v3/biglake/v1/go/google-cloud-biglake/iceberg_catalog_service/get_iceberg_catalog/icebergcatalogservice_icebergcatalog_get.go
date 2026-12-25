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

// [START biglake_v1_icebergcatalogservice_icebergcatalog_get]

import (
	"context"
	"fmt"
	"io"
	"time"

	biglake "cloud.google.com/go/biglake/apiv1"
	biglakepb "cloud.google.com/go/biglake/apiv1/biglakepb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// getIcebergCatalog retrieves an existing Iceberg catalog.
func getIcebergCatalog(ctx context.Context, w io.Writer, projectID string, catalogID string) error {
	name := fmt.Sprintf("projects/%s/catalogs/%s", projectID, catalogID)

	client, err := biglake.NewIcebergCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("NewIcebergCatalogClient: %w", err)
	}
	defer client.Close()

	req := &biglakepb.GetIcebergCatalogRequest{
		Name: name,
	}

	var catalog *biglakepb.IcebergCatalog
	// Retrying on NotFound accommodates propagation delay after catalog creation.
	const maxAttempts = 30
	for attempts := 0; attempts < maxAttempts; attempts++ {
		catalog, err = client.GetIcebergCatalog(ctx, req)
		if err == nil {
			break
		}
		if status.Code(err) != codes.NotFound || attempts == maxAttempts-1 {
			return fmt.Errorf("GetIcebergCatalog: %w", err)
		}
		select {
		case <-ctx.Done():
			return fmt.Errorf("GetIcebergCatalog: %w", ctx.Err())
		case <-time.After(3 * time.Second):
		}
	}

	fmt.Fprintf(w, "Retrieved Iceberg catalog: %s\n", catalog.GetName())
	return nil
}

// [END biglake_v1_icebergcatalogservice_icebergcatalog_get]