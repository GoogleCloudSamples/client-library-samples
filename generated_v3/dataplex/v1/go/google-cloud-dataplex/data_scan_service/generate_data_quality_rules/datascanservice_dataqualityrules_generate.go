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

// [START dataplex_v1_datascanservice_generate_data_quality_rules]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
)

// generateDataQualityRules generates recommended data quality rules based on profile scan results.
func generateDataQualityRules(ctx context.Context, w io.Writer, projectID string, locationID string, dataScanID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataScans/%s", projectID, locationID, dataScanID)

	client, err := dataplex.NewDataScanClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataScanClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.GenerateDataQualityRulesRequest{
		Name: name,
	}

	resp, err := client.GenerateDataQualityRules(ctx, req)
	if err != nil {
		return fmt.Errorf("GenerateDataQualityRules: %w", err)
	}

	fmt.Fprintf(w, "Generated %d rule(s):\n", len(resp.GetRule()))
	for _, rule := range resp.GetRule() {
		fmt.Fprintf(w, "- %v\n", rule)
	}

	return nil
}

// [END dataplex_v1_datascanservice_generate_data_quality_rules]