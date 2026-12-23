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

// [START retail_v2_catalogservice_completionconfig_get]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// getCompletionConfig retrieves the completion configuration for a catalog.
func getCompletionConfig(ctx context.Context, w io.Writer, locationID string, catalogID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/completionConfig", projectID, locationID, catalogID)

	client, err := retail.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating catalog client: %w", err)
	}
	defer client.Close()

	req := &retailpb.GetCompletionConfigRequest{
		Name: name,
	}

	resp, err := client.GetCompletionConfig(ctx, req)
	if err != nil {
		// Retail Search must be enabled on the catalog to retrieve completion configuration.
		if status.Code(err) == codes.FailedPrecondition {
			fmt.Fprintf(w, "Retail Search is not enabled for catalog %s in project %s.\n", catalogID, projectID)
			return nil
		}
		return fmt.Errorf("getting completion config %q in project %q and location %q: %w", name, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved completion config: %s\n", resp.GetName())

	return nil
}

// [END retail_v2_catalogservice_completionconfig_get]