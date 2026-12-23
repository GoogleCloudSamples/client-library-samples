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

// [START firestore_admin_firestoreadmin_database_create]

import (
	"context"
	"fmt"
	"io"

	firestore "cloud.google.com/go/firestore/apiv1/admin"
	adminpb "cloud.google.com/go/firestore/apiv1/admin/adminpb"
)

// createDatabase creates a Firestore database in the specified project.
func createDatabase(ctx context.Context, w io.Writer, projectID string, databaseID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)
	database := &adminpb.Database{
		LocationId: "nam5",
		Type:       adminpb.Database_FIRESTORE_NATIVE,
	}

	client, err := firestore.NewFirestoreAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewFirestoreAdminClient: %w", err)
	}
	defer client.Close()

	req := &adminpb.CreateDatabaseRequest{
		Parent:     parent,
		Database:   database,
		DatabaseId: databaseID,
	}

	op, err := client.CreateDatabase(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateDatabase: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Created database: %s\n", resp.GetName())
	return nil
}

// [END firestore_admin_firestoreadmin_database_create]