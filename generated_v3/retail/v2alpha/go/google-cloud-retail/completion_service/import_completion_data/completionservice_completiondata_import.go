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

// [START retail_v2alpha_completionservice_import_completion_data]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
	"google.golang.org/api/option"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// importCompletionData imports completion suggestions from a BigQuery table into a catalog.
func importCompletionData(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, datasetID string, tableID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)
	inputConfig := &retailpb.CompletionDataInputConfig{
		Source: &retailpb.CompletionDataInputConfig_BigQuerySource{
			BigQuerySource: &retailpb.BigQuerySource{
				ProjectId:  projectID,
				DatasetId:  datasetID,
				TableId:    tableID,
				DataSchema: "suggestions",
			},
		},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-retail.googleapis.com:443", locationID)))
	}

	client, err := retail.NewCompletionClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating CompletionClient in project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &retailpb.ImportCompletionDataRequest{
		Parent:      parent,
		InputConfig: inputConfig,
	}

	op, err := client.ImportCompletionData(ctx, req)
	if err != nil {
		if status.Code(err) == codes.FailedPrecondition {
			fmt.Fprintf(w, "Retail Search is not enabled for catalog %q in project %q. Enable Retail Search in the Google Cloud console to import completion data.\n", catalogID, projectID)
			return nil
		}
		return fmt.Errorf("importing completion data in catalog %q (project %q, location %q): %w", catalogID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		if status.Code(err) == codes.FailedPrecondition {
			fmt.Fprintf(w, "Retail Search is not enabled for catalog %q in project %q. Enable Retail Search in the Google Cloud console to import completion data.\n", catalogID, projectID)
			return nil
		}
		return fmt.Errorf("waiting for completion data import in catalog %q (project %q, location %q): %w", catalogID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Imported completion data successfully with %d error sample(s)\n", len(resp.GetErrorSamples()))

	return nil
}

// [END retail_v2alpha_completionservice_import_completion_data]