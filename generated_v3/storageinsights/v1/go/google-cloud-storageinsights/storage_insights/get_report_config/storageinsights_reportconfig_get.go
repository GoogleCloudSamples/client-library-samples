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

// [START storageinsights_v1_storageinsights_reportconfig_get]

import (
	"context"
	"fmt"
	"io"

	storageinsights "cloud.google.com/go/storageinsights/apiv1"
	"cloud.google.com/go/storageinsights/apiv1/storageinsightspb"
)

// getReportConfig retrieves an existing Storage Insights report configuration.
func getReportConfig(ctx context.Context, w io.Writer, projectID string, locationID string, reportConfigID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/reportConfigs/%s", projectID, locationID, reportConfigID)

	client, err := storageinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating storageinsights client: %w", err)
	}
	defer client.Close()

	req := &storageinsightspb.GetReportConfigRequest{
		Name: name,
	}

	resp, err := client.GetReportConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("getting report config %q in location %q for project %q: %w", reportConfigID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved report config: %s\n", resp.GetName())

	return nil
}

// [END storageinsights_v1_storageinsights_reportconfig_get]