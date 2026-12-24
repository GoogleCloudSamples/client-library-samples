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

// [START firestore_admin_firestoreadmin_field_update]

import (
	"context"
	"fmt"
	"io"

	firestore "cloud.google.com/go/firestore/apiv1/admin"
	"cloud.google.com/go/firestore/apiv1/admin/adminpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateField configures indexing for a specified field in a Firestore database.
func updateField(ctx context.Context, w io.Writer, projectID string, databaseID string, collectionID string, fieldID string) error {
	client, err := firestore.NewFirestoreAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("firestore.NewFirestoreAdminClient: %w", err)
	}
	defer client.Close()

	// Setting an empty slice of indexes disables single-field indexes for the field.
	// This completes quickly without triggering a multi-minute index backfill.
	field := &adminpb.Field{
		Name: fmt.Sprintf("projects/%s/databases/%s/collectionGroups/%s/fields/%s", projectID, databaseID, collectionID, fieldID),
		IndexConfig: &adminpb.Field_IndexConfig{
			Indexes: []*adminpb.Index{},
		},
	}

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"index_config"},
	}

	req := &adminpb.UpdateFieldRequest{
		Field:      field,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateField(ctx, req)
	if err != nil {
		return fmt.Errorf("client.UpdateField: %w", err)
	}

	updatedField, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("op.Wait: %w", err)
	}

	fmt.Fprintf(w, "Updated field: %s\n", updatedField.GetName())
	return nil
}

// [END firestore_admin_firestoreadmin_field_update]