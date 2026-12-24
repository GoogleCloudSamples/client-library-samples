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

// [START biglake_v1beta_hivemetastoreservice_hivetables_list]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/hive/apiv1beta"
	hivepb "cloud.google.com/go/biglake/hive/apiv1beta/hivepb"
	"google.golang.org/api/iterator"
)

// listHiveTables lists Hive tables within the specified database.
func listHiveTables(ctx context.Context, w io.Writer, catalogID string, databaseID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/catalogs/%s/databases/%s", projectID, catalogID, databaseID)

	client, err := biglake.NewHiveMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewHiveMetastoreClient failed: %w", err)
	}
	defer client.Close()

	req := &hivepb.ListHiveTablesRequest{
		Parent: parent,
	}

	it := client.ListHiveTables(ctx, req)
	for {
		table, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate hive tables: %w", err)
		}
		fmt.Fprintf(w, "Hive table: %s\n", table.GetName())
	}

	return nil
}

// [END biglake_v1beta_hivemetastoreservice_hivetables_list]