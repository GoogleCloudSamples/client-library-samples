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

// [START translate_v3_translationservice_import_data]

import (
	"context"
	"fmt"
	"io"
	"strings"

	translate "cloud.google.com/go/translate/apiv3"
	translatepb "cloud.google.com/go/translate/apiv3/translatepb"
)

// importData imports training or evaluation data into an existing translation dataset.
func importData(ctx context.Context, w io.Writer, projectID string, locationID string, datasetID string) error {
	dataset := fmt.Sprintf("projects/%s/locations/%s/datasets/%s", projectID, locationID, datasetID)
	inputConfig := &translatepb.DatasetInputConfig{
		InputFiles: []*translatepb.DatasetInputConfig_InputFile{
			{
				Usage: "TRAIN",
				Source: &translatepb.DatasetInputConfig_InputFile_GcsSource{
					GcsSource: &translatepb.GcsInputSource{
						InputUri: "gs://cloud-samples-data/translation/en_es.tsv",
					},
				},
			},
		},
	}

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewTranslationClient: %w", err)
	}
	defer client.Close()

	req := &translatepb.ImportDataRequest{
		Dataset:     dataset,
		InputConfig: inputConfig,
	}

	op, err := client.ImportData(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportData: %w", err)
	}

	if err := op.Wait(ctx); err != nil {
		// The client library reports an unsupported result type error when the
		// operation completes with an empty response payload.
		if !strings.Contains(err.Error(), "unsupported result type <nil>: <nil>") {
			return fmt.Errorf("Wait: %w", err)
		}
	}

	fmt.Fprintf(w, "Data imported into dataset: %s\n", dataset)
	return nil
}

// [END translate_v3_translationservice_import_data]