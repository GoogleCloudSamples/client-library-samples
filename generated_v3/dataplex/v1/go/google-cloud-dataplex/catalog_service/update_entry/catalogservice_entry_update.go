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

// [START dataplex_v1_catalogservice_entry_update]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateEntry updates an existing Dataplex Catalog entry.
func updateEntry(ctx context.Context, w io.Writer, projectID string, locationID string, entryGroupID string, entryID string) error {
	entry := &dataplexpb.Entry{
		Name: fmt.Sprintf("projects/%s/locations/%s/entryGroups/%s/entries/%s", projectID, locationID, entryGroupID, entryID),
		EntrySource: &dataplexpb.EntrySource{
			Description: "Updated description for the entry",
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"entry_source.description"},
	}

	client, err := dataplex.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating catalog client: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.UpdateEntryRequest{
		Entry:      entry,
		UpdateMask: updateMask,
	}

	res, err := client.UpdateEntry(ctx, req)
	if err != nil {
		return fmt.Errorf("updating entry %q in entry group %q, location %q, project %q: %w", entryID, entryGroupID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated entry: %s\n", res.GetName())
	return nil
}

// [END dataplex_v1_catalogservice_entry_update]