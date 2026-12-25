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

// [START firestore_admin_firestoreadmin_index_create]

import (
	"context"
	"fmt"
	"io"

	firestore "cloud.google.com/go/firestore/apiv1/admin"
	adminpb "cloud.google.com/go/firestore/apiv1/admin/adminpb"
)

// createIndex creates a composite index on a Firestore collection group.
func createIndex(ctx context.Context, w io.Writer, projectID string, databaseID string, collectionID string) error {
	parent := fmt.Sprintf("projects/%s/databases/%s/collectionGroups/%s", projectID, databaseID, collectionID)
	index := &adminpb.Index{
		QueryScope: adminpb.Index_COLLECTION_GROUP,
		Fields: []*adminpb.Index_IndexField{
			{
				FieldPath: "status",
				ValueMode: &adminpb.Index_IndexField_Order_{
					Order: adminpb.Index_IndexField_ASCENDING,
				},
			},
			{
				FieldPath: "create_time",
				ValueMode: &adminpb.Index_IndexField_Order_{
					Order: adminpb.Index_IndexField_DESCENDING,
				},
			},
		},
	}

	client, err := firestore.NewFirestoreAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewFirestoreAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &adminpb.CreateIndexRequest{
		Parent: parent,
		Index:  index,
	}

	op, err := client.CreateIndex(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateIndex failed: %w", err)
	}

	// CreateIndex initiates a long-running operation.
	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("CreateIndex operation failed: %w", err)
	}

	fmt.Fprintf(w, "Created index: %s\n", resp.GetName())
	return nil
}

// [END firestore_admin_firestoreadmin_index_create]