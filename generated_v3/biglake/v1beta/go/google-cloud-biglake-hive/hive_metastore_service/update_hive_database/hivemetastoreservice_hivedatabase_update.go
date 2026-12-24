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

// [START biglake_v1beta_hivemetastoreservice_hivedatabase_update]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/hive/apiv1beta"
	hivepb "cloud.google.com/go/biglake/hive/apiv1beta/hivepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateHiveDatabase updates an existing Hive database metadata in BigLake.
func updateHiveDatabase(ctx context.Context, w io.Writer, catalogID string, databaseID string, projectID string) error {
	hiveDatabase := &hivepb.HiveDatabase{
		Name:        fmt.Sprintf("projects/%s/catalogs/%s/databases/%s", projectID, catalogID, databaseID),
		Description: "Updated database description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := biglake.NewHiveMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewHiveMetastoreClient failed: %w", err)
	}
	defer client.Close()

	req := &hivepb.UpdateHiveDatabaseRequest{
		HiveDatabase: hiveDatabase,
		UpdateMask:   updateMask,
	}

	resp, err := client.UpdateHiveDatabase(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateHiveDatabase failed: %w", err)
	}

	fmt.Fprintf(w, "Updated Hive database: %s\n", resp.GetName())

	return nil
}

// [END biglake_v1beta_hivemetastoreservice_hivedatabase_update]