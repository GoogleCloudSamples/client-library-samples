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

// [START documentai_v1_documentprocessorservice_batch_process_documents]

import (
	"context"
	"fmt"
	"io"

	documentai "cloud.google.com/go/documentai/apiv1"
	"cloud.google.com/go/documentai/apiv1/documentaipb"
	"google.golang.org/api/option"
)

// batchProcessDocuments processes documents in batches using Document AI.
func batchProcessDocuments(ctx context.Context, w io.Writer, projectID string, locationID string, processorID string, gcsInputURI string, gcsOutputURI string) error {
	endpoint := fmt.Sprintf("%s-documentai.googleapis.com:443", locationID)
	client, err := documentai.NewDocumentProcessorClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("creating DocumentProcessorClient for location %q: %w", locationID, err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/processors/%s", projectID, locationID, processorID)

	gcsDocs := &documentaipb.GcsDocuments{
		Documents: []*documentaipb.GcsDocument{
			{
				GcsUri:   gcsInputURI,
				MimeType: "application/pdf",
			},
		},
	}
	inputDocuments := &documentaipb.BatchDocumentsInputConfig{
		Source: &documentaipb.BatchDocumentsInputConfig_GcsDocuments{
			GcsDocuments: gcsDocs,
		},
	}

	gcsOutput := &documentaipb.DocumentOutputConfig_GcsOutputConfig{
		GcsUri: gcsOutputURI,
	}
	documentOutputConfig := &documentaipb.DocumentOutputConfig{
		Destination: &documentaipb.DocumentOutputConfig_GcsOutputConfig_{
			GcsOutputConfig: gcsOutput,
		},
	}

	req := &documentaipb.BatchProcessRequest{
		Name:                 name,
		InputDocuments:       inputDocuments,
		DocumentOutputConfig: documentOutputConfig,
	}

	op, err := client.BatchProcessDocuments(ctx, req)
	if err != nil {
		return fmt.Errorf("batch processing documents with processor %q in project %q and location %q: %w", processorID, projectID, locationID, err)
	}

	if _, err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for batch processing with processor %q in project %q and location %q: %w", processorID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Batch processing operation completed: %s\n", op.Name())
	return nil
}

// [END documentai_v1_documentprocessorservice_batch_process_documents]