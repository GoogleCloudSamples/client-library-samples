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

// [START capacityplanner_v1beta_usageservice_export_usage_histories]

import (
	"context"
	"fmt"
	"io"

	capacityplanner "cloud.google.com/go/capacityplanner/apiv1beta"
	capacityplannerpb "cloud.google.com/go/capacityplanner/apiv1beta/capacityplannerpb"
)

// Use the ExportUsageHistories method.
func exportUsageHistories(ctx context.Context, w io.Writer, projectID string, locationID string, bucketID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	outputConfig := &capacityplannerpb.OutputConfig{
		Destination: &capacityplannerpb.OutputConfig_GcsDestination{
			GcsDestination: &capacityplannerpb.GcsDestination{
				Bucket: bucketID,
				Object: "usage_histories.json",
			},
		},
	}
	resourceType := "gce-vcpus"

	client, err := capacityplanner.NewUsageClient(ctx)
	if err != nil {
		return fmt.Errorf("creating UsageClient: %w", err)
	}
	defer client.Close()

	req := &capacityplannerpb.ExportUsageHistoriesRequest{
		Parent:       parent,
		OutputConfig: outputConfig,
		ResourceType: resourceType,
	}

	op, err := client.ExportUsageHistories(ctx, req)
	if err != nil {
		return fmt.Errorf("exporting usage histories for resource type %q in location %q, project %q: %w", resourceType, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for export usage histories operation in location %q, project %q: %w", locationID, projectID, err)
	}

	fmt.Fprintf(w, "Exported usage histories: %v\n", resp)
	return nil
}

// [END capacityplanner_v1beta_usageservice_export_usage_histories]