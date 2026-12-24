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

// [START storageinsights_v1_storageinsights_datasetconfig_get]

import (
	"context"
	"fmt"
	"io"

	storageinsights "cloud.google.com/go/storageinsights/apiv1"
	storageinsightspb "cloud.google.com/go/storageinsights/apiv1/storageinsightspb"
)

// getDatasetConfig retrieves a Storage Insights dataset configuration.
func getDatasetConfig(ctx context.Context, w io.Writer, projectID string, locationID string, datasetConfigID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/datasetConfigs/%s", projectID, locationID, datasetConfigID)

	client, err := storageinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed (project=%s, location=%s, datasetConfig=%s): %w", projectID, locationID, datasetConfigID, err)
	}
	defer client.Close()

	req := &storageinsightspb.GetDatasetConfigRequest{
		Name: name,
	}

	resp, err := client.GetDatasetConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("GetDatasetConfig failed (project=%s, location=%s, datasetConfig=%s): %w", projectID, locationID, datasetConfigID, err)
	}

	fmt.Fprintf(w, "Resource ID: %s\n", resp.GetName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", resp.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "Dataset Config State: %s\n", resp.GetDatasetConfigState())
	fmt.Fprintf(w, "Retention Period Days: %d\n", resp.GetRetentionPeriodDays())
	fmt.Fprintf(w, "UID: %s\n", resp.GetUid())

	return nil
}

// [END storageinsights_v1_storageinsights_datasetconfig_get]