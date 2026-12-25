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

// [START backupdr_v1beta_backupdr_datasource_get]

import (
	"context"
	"fmt"
	"io"

	backupdr "cloud.google.com/go/backupdr/apiv1beta"
	backupdrpb "cloud.google.com/go/backupdr/apiv1beta/backupdrpb"
)

// getDataSource retrieves an existing data source from a backup vault.
func getDataSource(ctx context.Context, w io.Writer, projectID string, locationID string, backupVaultID string, dataSourceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/backupVaults/%s/dataSources/%s", projectID, locationID, backupVaultID, dataSourceID)

	client, err := backupdr.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &backupdrpb.GetDataSourceRequest{
		Name: name,
	}

	dataSource, err := client.GetDataSource(ctx, req)
	if err != nil {
		return fmt.Errorf("getting data source %q in backup vault %q, location %q, project %q: %w", dataSourceID, backupVaultID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved data source: %s\n", dataSource.GetName())

	return nil
}

// [END backupdr_v1beta_backupdr_datasource_get]