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

// [START dataplex_v1_metadataservice_entity_delete]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// deleteEntity deletes a metadata entity from a Dataplex lake and zone.
func deleteEntity(ctx context.Context, w io.Writer, locationID string, lakeID string, zoneID string, entityID string, projectID string, etag string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/lakes/%s/zones/%s/entities/%s", projectID, locationID, lakeID, zoneID, entityID)

	client, err := dataplex.NewMetadataRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewMetadataRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.DeleteEntityRequest{
		Name: name,
		Etag: etag,
	}

	if err := client.DeleteEntity(ctx, req); err != nil {
		return fmt.Errorf("DeleteEntity failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted entity: %s\n", name)
	return nil
}

// [END dataplex_v1_metadataservice_entity_delete]
