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

// [START datastore_v1_datastoreadmin_index_delete]

import (
	"context"
	"fmt"
	"io"

	datastore "cloud.google.com/go/datastore/admin/apiv1"
	"cloud.google.com/go/datastore/admin/apiv1/adminpb"
)

// deleteIndex deletes an existing composite index.
func deleteIndex(ctx context.Context, w io.Writer, projectID string, indexID string) error {
	client, err := datastore.NewDatastoreAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDatastoreAdminClient: %w", err)
	}
	defer client.Close()

	req := &adminpb.DeleteIndexRequest{
		ProjectId: projectID,
		IndexId:   indexID,
	}

	op, err := client.DeleteIndex(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteIndex: %w", err)
	}

	// DeleteIndex is a long-running operation that must be awaited.
	index, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Deleted index: %s\n", index.GetIndexId())
	return nil
}

// [END datastore_v1_datastoreadmin_index_delete]