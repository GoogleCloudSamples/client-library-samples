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

// [START biglake_v1_hivemetastoreservice_hivetable_create]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/hive/apiv1"
	hivepb "cloud.google.com/go/biglake/hive/apiv1/hivepb"
)

// createHiveTable creates a new Hive table under a specified database.
func createHiveTable(ctx context.Context, w io.Writer, catalogID string, databaseID string, hiveTableID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/catalogs/%s/databases/%s", projectID, catalogID, databaseID)

	column := &hivepb.FieldSchema{
		Name: "id",
		Type: "bigint",
	}
	storageDescriptor := &hivepb.StorageDescriptor{
		Columns: []*hivepb.FieldSchema{column},
	}
	hiveTable := &hivepb.HiveTable{
		StorageDescriptor: storageDescriptor,
	}

	client, err := biglake.NewHiveMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewHiveMetastoreClient failed: %w", err)
	}
	defer client.Close()

	req := &hivepb.CreateHiveTableRequest{
		Parent:      parent,
		HiveTableId: hiveTableID,
		HiveTable:   hiveTable,
	}

	response, err := client.CreateHiveTable(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateHiveTable failed: %w", err)
	}

	fmt.Fprintf(w, "Created Hive table: %s\n", response.GetName())
	return nil
}

// [END biglake_v1_hivemetastoreservice_hivetable_create]