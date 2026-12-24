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

// [START dataplex_v1_catalogservice_metadatafeed_delete]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// deleteMetadataFeed deletes an existing metadata feed in Dataplex Catalog.
func deleteMetadataFeed(ctx context.Context, w io.Writer, locationID string, metadataFeedID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/metadataFeeds/%s", projectID, locationID, metadataFeedID)

	client, err := dataplex.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CatalogClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.DeleteMetadataFeedRequest{
		Name: name,
	}

	op, err := client.DeleteMetadataFeed(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting metadata feed %q in project %q, location %q: %w", metadataFeedID, projectID, locationID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for deletion of metadata feed %q in project %q, location %q: %w", metadataFeedID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted metadata feed: %s\n", name)
	return nil
}

// [END dataplex_v1_catalogservice_metadatafeed_delete]