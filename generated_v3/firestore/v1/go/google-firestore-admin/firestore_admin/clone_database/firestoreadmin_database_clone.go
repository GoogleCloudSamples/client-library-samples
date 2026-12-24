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

// [START firestore_admin_firestoreadmin_clone_database]

import (
	"context"
	"fmt"
	"io"
	"time"

	firestore "cloud.google.com/go/firestore/apiv1/admin"
	adminpb "cloud.google.com/go/firestore/apiv1/admin/adminpb"
	"google.golang.org/protobuf/types/known/timestamppb"
)

// cloneDatabase clones an existing Firestore database from a point-in-time recovery snapshot.
func cloneDatabase(ctx context.Context, w io.Writer, databaseID string, projectID string, sourceDatabaseID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)
	pitrSnapshot := &adminpb.PitrSnapshot{
		Database:     fmt.Sprintf("projects/%s/databases/%s", projectID, sourceDatabaseID),
		SnapshotTime: timestamppb.New(time.Now().Add(-3 * time.Minute).Truncate(time.Minute)),
	}

	client, err := firestore.NewFirestoreAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("error: NewFirestoreAdminClient failed (project_id=%s): %w", projectID, err)
	}
	defer client.Close()

	req := &adminpb.CloneDatabaseRequest{
		Parent:       parent,
		DatabaseId:   databaseID,
		PitrSnapshot: pitrSnapshot,
	}

	op, err := client.CloneDatabase(ctx, req)
	if err != nil {
		return fmt.Errorf("error: CloneDatabase failed (project_id=%s, database_id=%s, source_database_id=%s): %w", projectID, databaseID, sourceDatabaseID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("error: CloneDatabase operation failed (project_id=%s, database_id=%s, source_database_id=%s): %w", projectID, databaseID, sourceDatabaseID, err)
	}

	fmt.Fprintf(w, "Resource ID: %s\n", resp.GetName())
	fmt.Fprintf(w, "Creation Date: %s\n", resp.GetCreateTime().AsTime().Format(time.RFC3339))
	fmt.Fprintf(w, "Location: %s\n", resp.GetLocationId())
	fmt.Fprintf(w, "Type: %s\n", resp.GetType().String())
	return nil
}

// [END firestore_admin_firestoreadmin_clone_database]