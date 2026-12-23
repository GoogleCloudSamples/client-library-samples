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

// [START translate_v3_translationservice_model_create]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// createModel trains a custom translation model.
func createModel(ctx context.Context, w io.Writer, projectID string, locationID string, datasetID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	model := &translatepb.Model{
		DisplayName: "example_model",
		Dataset:     fmt.Sprintf("projects/%s/locations/%s/datasets/%s", projectID, locationID, datasetID),
	}

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewTranslationClient: %w", err)
	}
	defer client.Close()

	req := &translatepb.CreateModelRequest{
		Parent: parent,
		Model:  model,
	}

	// CreateModel initiates a long-running operation to train the model.
	op, err := client.CreateModel(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateModel: %w", err)
	}

	// Poll checks the status of the long-running model creation operation.
	resp, err := op.Poll(ctx)
	if err != nil {
		if meta, metaErr := op.Metadata(); metaErr == nil && meta != nil && meta.GetError() != nil {
			return fmt.Errorf("Poll: %w (metadata error: code=%d message=%s)", err, meta.GetError().GetCode(), meta.GetError().GetMessage())
		}
		return fmt.Errorf("Poll: %w", err)
	}

	if resp != nil {
		fmt.Fprintf(w, "Created model: %s\n", resp.GetName())
	} else {
		fmt.Fprintf(w, "CreateModel operation started: %s\n", op.Name())
	}

	return nil
}

// [END translate_v3_translationservice_model_create]
