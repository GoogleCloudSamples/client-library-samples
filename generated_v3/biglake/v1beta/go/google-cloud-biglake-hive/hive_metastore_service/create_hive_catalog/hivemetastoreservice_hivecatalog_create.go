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

// [START biglake_v1beta_hivemetastoreservice_hivecatalog_create]

import (
	"context"
	"fmt"
	"io"

	biglake "cloud.google.com/go/biglake/hive/apiv1beta"
	hivepb "cloud.google.com/go/biglake/hive/apiv1beta/hivepb"
)

// createHiveCatalog creates a Hive catalog in BigLake Metastore.
func createHiveCatalog(ctx context.Context, w io.Writer, hiveCatalogID string, projectID string, locationURI string) error {
	primaryLocation := "us-central1"
	parent := fmt.Sprintf("projects/%s", projectID)
	hiveCatalog := &hivepb.HiveCatalog{
		LocationUri: locationURI,
	}

	client, err := biglake.NewHiveMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("biglake.NewHiveMetastoreClient: %w", err)
	}
	defer client.Close()

	req := &hivepb.CreateHiveCatalogRequest{
		Parent:          parent,
		HiveCatalogId:   hiveCatalogID,
		HiveCatalog:     hiveCatalog,
		PrimaryLocation: primaryLocation,
	}

	resp, err := client.CreateHiveCatalog(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateHiveCatalog: %w", err)
	}

	fmt.Fprintf(w, "Created Hive catalog: %s in %s\n", resp.GetName(), primaryLocation)
	return nil
}

// [END biglake_v1beta_hivemetastoreservice_hivecatalog_create]
