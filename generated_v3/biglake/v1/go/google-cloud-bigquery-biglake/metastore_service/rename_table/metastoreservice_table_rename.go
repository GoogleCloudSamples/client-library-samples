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

// [START biglake_v1_metastoreservice_rename_table]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/bigquery/biglake/apiv1"
	"cloud.google.com/go/bigquery/biglake/apiv1/biglakepb"
)

// renameTable renames an existing BigLake table to a new table identifier.
func renameTable(ctx context.Context, w io.Writer, locationID string, catalogID string, databaseID string, tableID string, newTableID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/databases/%s/tables/%s", projectID, locationID, catalogID, databaseID, tableID)
	newName := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/databases/%s/tables/%s", projectID, locationID, catalogID, databaseID, newTableID)

	client, err := biglake.NewMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("creating metastore client: %w", err)
	}
	defer client.Close()

	req := &biglakepb.RenameTableRequest{
		Name:    name,
		NewName: newName,
	}

	renamedTable, err := client.RenameTable(ctx, req)
	if err != nil {
		return fmt.Errorf("renaming table %q to %q in project %q, location %q: %w", tableID, newTableID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Renamed table: %s\n", renamedTable.GetName())

	return nil
}

// [END biglake_v1_metastoreservice_rename_table]