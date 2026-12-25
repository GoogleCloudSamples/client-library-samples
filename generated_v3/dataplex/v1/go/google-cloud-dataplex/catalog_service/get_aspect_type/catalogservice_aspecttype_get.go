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

// [START dataplex_v1_catalogservice_aspecttype_get]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// getAspectType retrieves an aspect type in Dataplex Catalog.
func getAspectType(ctx context.Context, w io.Writer, locationID string, aspectTypeID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/aspectTypes/%s", projectID, locationID, aspectTypeID)

	client, err := dataplex.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CatalogClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.GetAspectTypeRequest{
		Name: name,
	}

	aspectType, err := client.GetAspectType(ctx, req)
	if err != nil {
		return fmt.Errorf("getting aspect type %q in project %q and location %q: %w", aspectTypeID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved aspect type: %s\n", aspectType.GetName())
	return nil
}

// [END dataplex_v1_catalogservice_aspecttype_get]