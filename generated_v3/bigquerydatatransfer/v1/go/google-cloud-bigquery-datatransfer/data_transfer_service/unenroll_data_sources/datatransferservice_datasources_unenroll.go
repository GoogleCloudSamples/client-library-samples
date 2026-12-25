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

// [START bigquerydatatransfer_v1_datatransferservice_unenroll_data_sources]

import (
	"context"
	"fmt"
	"io"

	datatransfer "cloud.google.com/go/bigquery/datatransfer/apiv1"
	"cloud.google.com/go/bigquery/datatransfer/apiv1/datatransferpb"
)

// Use the UnenrollDataSources method.
func unenrollDataSources(ctx context.Context, w io.Writer, projectID string, locationID string, dataSourceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := datatransfer.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &datatransferpb.UnenrollDataSourcesRequest{
		Name:          name,
		DataSourceIds: []string{dataSourceID},
	}

	if err := client.UnenrollDataSources(ctx, req); err != nil {
		return fmt.Errorf("unenrolling data source %q in project %q and location %q: %w", dataSourceID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Unenrolled data source %s\n", dataSourceID)
	return nil
}

// [END bigquerydatatransfer_v1_datatransferservice_unenroll_data_sources]