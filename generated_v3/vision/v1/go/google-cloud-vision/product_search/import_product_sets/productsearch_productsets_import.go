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

// [START vision_v1_productsearch_import_product_sets]

import (
	"context"
	"fmt"
	"io"

	vision "cloud.google.com/go/vision/v2/apiv1"
	"cloud.google.com/go/vision/v2/apiv1/visionpb"
)

// importProductSets imports product sets from a Cloud Storage CSV file.
func importProductSets(ctx context.Context, w io.Writer, projectID string, locationID string, gcsInputURI string) error {
	// Vision Product Search is supported in us-west1, us-east1, asia-east1, and europe-west1.
	switch locationID {
	case "us-west1", "us-east1", "asia-east1", "europe-west1":
	default:
		locationID = "us-west1"
	}

	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	gcsSource := &visionpb.ImportProductSetsGcsSource{
		CsvFileUri: gcsInputURI,
	}
	inputConfig := &visionpb.ImportProductSetsInputConfig{
		Source: &visionpb.ImportProductSetsInputConfig_GcsSource{
			GcsSource: gcsSource,
		},
	}

	client, err := vision.NewProductSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("creating product search client: %w", err)
	}
	defer client.Close()

	req := &visionpb.ImportProductSetsRequest{
		Parent:      parent,
		InputConfig: inputConfig,
	}

	op, err := client.ImportProductSets(ctx, req)
	if err != nil {
		return fmt.Errorf("importing product sets in project %q, location %q: %w", projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for product sets import in project %q, location %q: %w", projectID, locationID, err)
	}

	fmt.Fprintf(w, "Imported %d reference images.\n", len(resp.GetReferenceImages()))
	for _, status := range resp.GetStatuses() {
		if status.GetCode() != 0 {
			fmt.Fprintf(w, "Status: %s\n", status.GetMessage())
		}
	}

	return nil
}

// [END vision_v1_productsearch_import_product_sets]