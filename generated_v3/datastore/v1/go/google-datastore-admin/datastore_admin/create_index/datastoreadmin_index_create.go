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

// [START datastore_v1_datastoreadmin_index_create]

import (
	"context"
	"fmt"
	"io"

	datastore "cloud.google.com/go/datastore/admin/apiv1"
	"cloud.google.com/go/datastore/admin/apiv1/adminpb"
)

// createIndex creates a composite index in Datastore.
func createIndex(ctx context.Context, w io.Writer, projectID string) error {
	client, err := datastore.NewDatastoreAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDatastoreAdminClient: %w", err)
	}
	defer client.Close()

	// Datastore requires at least two properties for composite indexes.
	index := &adminpb.Index{
		Kind:     "Task",
		Ancestor: adminpb.Index_NONE,
		Properties: []*adminpb.Index_IndexedProperty{
			{
				Name:      "category",
				Direction: adminpb.Index_ASCENDING,
			},
			{
				Name:      "priority",
				Direction: adminpb.Index_DESCENDING,
			},
		},
	}

	req := &adminpb.CreateIndexRequest{
		ProjectId: projectID,
		Index:     index,
	}

	op, err := client.CreateIndex(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateIndex: %w", err)
	}

	createdIndex, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Created index: %s\n", createdIndex.GetIndexId())
	return nil
}

// [END datastore_v1_datastoreadmin_index_create]