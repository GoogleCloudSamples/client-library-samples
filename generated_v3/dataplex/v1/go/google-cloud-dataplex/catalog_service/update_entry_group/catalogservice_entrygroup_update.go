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

// [START dataplex_v1_catalogservice_entrygroup_update]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	dataplexpb "cloud.google.com/go/dataplex/apiv1/dataplexpb"
	fieldmaskpb "google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateEntryGroup updates an existing entry group in Google Cloud Dataplex.
func updateEntryGroup(ctx context.Context, w io.Writer, projectID string, locationID string, entryGroupID string) error {
	entryGroup := &dataplexpb.EntryGroup{
		Name:        fmt.Sprintf("projects/%s/locations/%s/entryGroups/%s", projectID, locationID, entryGroupID),
		Description: "Updated description for entry group",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := dataplex.NewCatalogClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CatalogClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.UpdateEntryGroupRequest{
		EntryGroup: entryGroup,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateEntryGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("updating entry group %q in project %q and location %q: %w", entryGroupID, projectID, locationID, err)
	}

	updatedEntryGroup, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for entry group %q update in project %q and location %q: %w", entryGroupID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated entry group: %s\n", updatedEntryGroup.GetName())
	return nil
}

// [END dataplex_v1_catalogservice_entrygroup_update]