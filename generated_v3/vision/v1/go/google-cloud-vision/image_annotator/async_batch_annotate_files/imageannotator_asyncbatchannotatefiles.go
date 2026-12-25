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

// [START vision_v1_imageannotator_async_batch_annotate_files]

import (
	"context"
	"fmt"
	"io"

	vision "cloud.google.com/go/vision/v2/apiv1"
	"cloud.google.com/go/vision/v2/apiv1/visionpb"
)

// asyncBatchAnnotateFiles performs asynchronous text detection on a PDF file in Cloud Storage.
func asyncBatchAnnotateFiles(ctx context.Context, w io.Writer, gcsSourceURI, gcsDestinationURI string) error {
	client, err := vision.NewImageAnnotatorClient(ctx)
	if err != nil {
		return fmt.Errorf("NewImageAnnotatorClient: %w", err)
	}
	defer client.Close()

	inputConfig := &visionpb.InputConfig{
		GcsSource: &visionpb.GcsSource{
			Uri: gcsSourceURI,
		},
		MimeType: "application/pdf",
	}

	outputConfig := &visionpb.OutputConfig{
		GcsDestination: &visionpb.GcsDestination{
			Uri: gcsDestinationURI,
		},
	}

	features := []*visionpb.Feature{
		{
			Type: visionpb.Feature_DOCUMENT_TEXT_DETECTION,
		},
	}

	requests := []*visionpb.AsyncAnnotateFileRequest{
		{
			InputConfig:  inputConfig,
			Features:     features,
			OutputConfig: outputConfig,
		},
	}

	req := &visionpb.AsyncBatchAnnotateFilesRequest{
		Requests: requests,
	}

	operation, err := client.AsyncBatchAnnotateFiles(ctx, req)
	if err != nil {
		return fmt.Errorf("AsyncBatchAnnotateFiles: %w", err)
	}

	resp, err := operation.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	for _, response := range resp.GetResponses() {
		destinationURI := response.GetOutputConfig().GetGcsDestination().GetUri()
		fmt.Fprintf(w, "Batch file annotation output written to: %s\n", destinationURI)
	}

	return nil
}

// [END vision_v1_imageannotator_async_batch_annotate_files]
