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

// [START dataplex_v1_catalogservice_metadatajob_cancel]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// cancelMetadataJob cancels a running metadata job in Dataplex Catalog.
func cancelMetadataJob(ctx context.Context, w io.Writer, locationID string, metadataJobID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/metadataJobs/%s", projectID, locationID, metadataJobID)

	client, err := dataplex.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CatalogClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.CancelMetadataJobRequest{
		Name: name,
	}

	if err := client.CancelMetadataJob(ctx, req); err != nil {
		return fmt.Errorf("canceling metadata job %q in location %q and project %q: %w", metadataJobID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Successfully canceled metadata job: %s\n", name)
	return nil
}

// [END dataplex_v1_catalogservice_metadatajob_cancel]