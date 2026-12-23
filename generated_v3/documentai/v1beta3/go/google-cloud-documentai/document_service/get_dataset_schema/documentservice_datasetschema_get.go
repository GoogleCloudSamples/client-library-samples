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

// [START documentai_v1beta3_documentservice_datasetschema_get]

import (
	"context"
	"fmt"
	"io"

	documentai "cloud.google.com/go/documentai/apiv1beta3"
	"cloud.google.com/go/documentai/apiv1beta3/documentaipb"
	"google.golang.org/api/option"
)

// getDatasetSchema retrieves the schema associated with a processor dataset.
func getDatasetSchema(ctx context.Context, w io.Writer, projectID string, locationID string, processorID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/processors/%s/dataset/datasetSchema", projectID, locationID, processorID)

	// Document AI regional endpoints require the location-specific endpoint format.
	endpoint := fmt.Sprintf("%s-documentai.googleapis.com:443", locationID)
	client, err := documentai.NewDocumentClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewDocumentClient failed: %w", err)
	}
	defer client.Close()

	req := &documentaipb.GetDatasetSchemaRequest{
		Name: name,
	}

	resp, err := client.GetDatasetSchema(ctx, req)
	if err != nil {
		return fmt.Errorf("GetDatasetSchema: %w", err)
	}

	fmt.Fprintf(w, "Dataset schema name: %s\n", resp.GetName())

	return nil
}

// [END documentai_v1beta3_documentservice_datasetschema_get]