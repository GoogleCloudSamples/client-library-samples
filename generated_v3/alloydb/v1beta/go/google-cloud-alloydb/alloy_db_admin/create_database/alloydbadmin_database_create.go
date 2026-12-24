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

// [START alloydb_v1beta_alloydbadmin_database_create]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	alloydbpb "cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
)

// createDatabase creates a new database in an existing AlloyDB cluster.
func createDatabase(ctx context.Context, w io.Writer, databaseID string, projectID string, locationID string, clusterID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/clusters/%s", projectID, locationID, clusterID)
	database := &alloydbpb.Database{
		Charset: "UTF8",
	}

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.CreateDatabaseRequest{
		Parent:     parent,
		DatabaseId: databaseID,
		Database:   database,
	}

	resp, err := client.CreateDatabase(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateDatabase failed: %w", err)
	}

	fmt.Fprintf(w, "Created database: %s\n", resp.GetName())
	return nil
}

// [END alloydb_v1beta_alloydbadmin_database_create]