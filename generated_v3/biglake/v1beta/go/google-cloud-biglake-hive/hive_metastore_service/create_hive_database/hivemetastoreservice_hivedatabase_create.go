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

// [START biglake_v1beta_hivemetastoreservice_hivedatabase_create]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/hive/apiv1beta"
	hivepb "cloud.google.com/go/biglake/hive/apiv1beta/hivepb"
)

// createHiveDatabase creates a new Hive database under the specified catalog.
func createHiveDatabase(ctx context.Context, w io.Writer, catalogID string, hiveDatabaseID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/catalogs/%s", projectID, catalogID)
	hiveDatabase := &hivepb.HiveDatabase{
		Description: "Example Hive database",
	}

	client, err := biglake.NewHiveMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewHiveMetastoreClient failed: %w", err)
	}
	defer client.Close()

	req := &hivepb.CreateHiveDatabaseRequest{
		Parent:         parent,
		HiveDatabaseId: hiveDatabaseID,
		HiveDatabase:   hiveDatabase,
	}

	resp, err := client.CreateHiveDatabase(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateHiveDatabase: %w", err)
	}

	fmt.Fprintf(w, "Created Hive database: %s\n", resp.GetName())
	return nil
}

// [END biglake_v1beta_hivemetastoreservice_hivedatabase_create]
