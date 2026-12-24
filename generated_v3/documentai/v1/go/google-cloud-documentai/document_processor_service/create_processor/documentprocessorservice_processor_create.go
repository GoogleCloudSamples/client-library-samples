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

// [START documentai_v1_documentprocessorservice_processor_create]

import (
	"context"
	"fmt"
	"io"

	documentai "cloud.google.com/go/documentai/apiv1"
	"cloud.google.com/go/documentai/apiv1/documentaipb"
	"google.golang.org/api/option"
)

// createProcessor creates a Document AI processor in the specified project and location.
func createProcessor(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	processor := &documentaipb.Processor{
		DisplayName: "example-ocr-processor",
		Type:        "OCR_PROCESSOR",
	}

	endpoint := fmt.Sprintf("%s-documentai.googleapis.com:443", locationID)
	client, err := documentai.NewDocumentProcessorClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewDocumentProcessorClient: %w", err)
	}
	defer client.Close()

	req := &documentaipb.CreateProcessorRequest{
		Parent:    parent,
		Processor: processor,
	}

	createdProcessor, err := client.CreateProcessor(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateProcessor: %w", err)
	}

	fmt.Fprintf(w, "Processor created: %s\n", createdProcessor.GetName())
	fmt.Fprintf(w, "Display Name: %s\n", createdProcessor.GetDisplayName())
	if createdProcessor.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", createdProcessor.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "State: %s\n", createdProcessor.GetState())
	fmt.Fprintf(w, "Type: %s\n", createdProcessor.GetType())
	return nil
}

// [END documentai_v1_documentprocessorservice_processor_create]