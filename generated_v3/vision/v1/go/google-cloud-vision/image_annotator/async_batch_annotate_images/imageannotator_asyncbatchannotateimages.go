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

// [START vision_v1_imageannotator_async_batch_annotate_images]

import (
	"context"
	"fmt"
	"io"

	vision "cloud.google.com/go/vision/v2/apiv1"
	"cloud.google.com/go/vision/v2/apiv1/visionpb"
)

// Annotates images asynchronously and writes the results to Cloud Storage.
func asyncBatchAnnotateImages(ctx context.Context, w io.Writer, bucketName string) error {
	client, err := vision.NewImageAnnotatorClient(ctx)
	if err != nil {
		return fmt.Errorf("vision.NewImageAnnotatorClient: %w", err)
	}
	defer client.Close()

	feature := &visionpb.Feature{
		Type: visionpb.Feature_LABEL_DETECTION,
	}
	image := &visionpb.Image{
		Source: &visionpb.ImageSource{
			ImageUri: fmt.Sprintf("gs://%s/image.png", bucketName),
		},
	}
	requests := []*visionpb.AnnotateImageRequest{
		{
			Image:    image,
			Features: []*visionpb.Feature{feature},
		},
	}
	outputConfig := &visionpb.OutputConfig{
		GcsDestination: &visionpb.GcsDestination{
			Uri: fmt.Sprintf("gs://%s/output/", bucketName),
		},
	}

	req := &visionpb.AsyncBatchAnnotateImagesRequest{
		Requests:     requests,
		OutputConfig: outputConfig,
	}

	// Long-running operation initiated for offline batch processing.
	op, err := client.AsyncBatchAnnotateImages(ctx, req)
	if err != nil {
		return fmt.Errorf("client.AsyncBatchAnnotateImages: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("op.Wait: %w", err)
	}

	fmt.Fprintf(w, "Batch image annotation complete. Output written to: %s\n", resp.GetOutputConfig().GetGcsDestination().GetUri())

	return nil
}

// [END vision_v1_imageannotator_async_batch_annotate_images]