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

// [START biglake_v1beta_hivemetastoreservice_hivecatalog_delete]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/hive/apiv1beta"
	hivepb "cloud.google.com/go/biglake/hive/apiv1beta/hivepb"
)

// deleteHiveCatalog deletes a BigLake Hive catalog.
func deleteHiveCatalog(ctx context.Context, w io.Writer, catalogID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/catalogs/%s", projectID, catalogID)

	client, err := biglake.NewHiveMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewHiveMetastoreClient: %w", err)
	}
	defer client.Close()

	req := &hivepb.DeleteHiveCatalogRequest{
		Name: name,
	}

	if err := client.DeleteHiveCatalog(ctx, req); err != nil {
		return fmt.Errorf("DeleteHiveCatalog: %w", err)
	}

	fmt.Fprintf(w, "Deleted Hive catalog: %s\n", name)
	return nil
}

// [END biglake_v1beta_hivemetastoreservice_hivecatalog_delete]