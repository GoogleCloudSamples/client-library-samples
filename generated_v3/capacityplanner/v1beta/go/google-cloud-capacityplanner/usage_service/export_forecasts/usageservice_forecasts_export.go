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

// [START capacityplanner_v1beta_usageservice_export_forecasts]

import (
	"context"
	"fmt"
	"io"

	capacityplanner "cloud.google.com/go/capacityplanner/apiv1beta"
	capacityplannerpb "cloud.google.com/go/capacityplanner/apiv1beta/capacityplannerpb"
)

// exportForecasts exports capacity planning forecasts to Cloud Storage.
func exportForecasts(ctx context.Context, w io.Writer, projectID string, locationID string, bucketName string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	resourceType := "gce-vcpus"
	outputConfig := &capacityplannerpb.OutputConfig{
		Destination: &capacityplannerpb.OutputConfig_GcsDestination{
			GcsDestination: &capacityplannerpb.GcsDestination{
				Bucket: bucketName,
				Object: "forecasts/export.csv",
			},
		},
	}

	client, err := capacityplanner.NewUsageClient(ctx)
	if err != nil {
		return fmt.Errorf("NewUsageClient failed: %w", err)
	}
	defer client.Close()

	req := &capacityplannerpb.ExportForecastsRequest{
		Parent:       parent,
		ResourceType: resourceType,
		OutputConfig: outputConfig,
	}

	op, err := client.ExportForecasts(ctx, req)
	if err != nil {
		return fmt.Errorf("ExportForecasts failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for operation failed: %w", err)
	}

	fmt.Fprintf(w, "Exported forecasts: %s\n", resp.GetResponse())
	return nil
}

// [END capacityplanner_v1beta_usageservice_export_forecasts]