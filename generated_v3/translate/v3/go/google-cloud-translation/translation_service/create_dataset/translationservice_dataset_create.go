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

// [START translate_v3_translationservice_dataset_create]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// createDataset creates a dataset for translation models.
func createDataset(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	dataset := &translatepb.Dataset{
		DisplayName:        "example-dataset",
		SourceLanguageCode: "en",
		TargetLanguageCode: "es",
	}

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating translation client: %w", err)
	}
	defer client.Close()

	req := &translatepb.CreateDatasetRequest{
		Parent:  parent,
		Dataset: dataset,
	}

	op, err := client.CreateDataset(ctx, req)
	if err != nil {
		return fmt.Errorf("creating dataset in location %q for project %q: %w", locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for dataset creation in location %q for project %q: %w", locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created dataset: %s\n", resp.GetName())

	return nil
}

// [END translate_v3_translationservice_dataset_create]