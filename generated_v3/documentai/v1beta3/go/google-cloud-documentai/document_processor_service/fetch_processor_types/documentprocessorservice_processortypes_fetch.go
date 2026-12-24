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

// [START documentai_v1beta3_documentprocessorservice_fetch_processor_types]

import (
	"context"
	"fmt"
	"io"

	documentai "cloud.google.com/go/documentai/apiv1beta3"
	"cloud.google.com/go/documentai/apiv1beta3/documentaipb"
	"google.golang.org/api/option"
)

// fetchProcessorTypes fetches all available processor types in a given project and location.
func fetchProcessorTypes(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	endpoint := fmt.Sprintf("%s-documentai.googleapis.com:443", locationID)
	client, err := documentai.NewDocumentProcessorClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("creating DocumentProcessorClient for project %q, location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &documentaipb.FetchProcessorTypesRequest{
		Parent: parent,
	}

	resp, err := client.FetchProcessorTypes(ctx, req)
	if err != nil {
		return fmt.Errorf("fetching processor types for project %q, location %q: %w", projectID, locationID, err)
	}

	fmt.Fprintln(w, "Available Processor Types:")
	for _, pt := range resp.GetProcessorTypes() {
		fmt.Fprintf(w, "- Type: %s, Category: %s\n", pt.GetType(), pt.GetCategory())
	}

	return nil
}

// [END documentai_v1beta3_documentprocessorservice_fetch_processor_types]