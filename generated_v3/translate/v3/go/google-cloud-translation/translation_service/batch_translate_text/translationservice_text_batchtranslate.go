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

// [START translate_v3_translationservice_batch_translate_text]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// batchTranslateText translates a batch of text files stored in Cloud Storage.
func batchTranslateText(ctx context.Context, w io.Writer, projectID string, locationID string, gcsInputURI string, gcsOutputURI string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	sourceLanguageCode := "en"
	targetLanguageCodes := []string{"es"}

	gcsSource := &translatepb.GcsSource{
		InputUri: gcsInputURI,
	}
	inputConfigs := []*translatepb.InputConfig{
		{
			Source: &translatepb.InputConfig_GcsSource{
				GcsSource: gcsSource,
			},
			MimeType: "text/plain",
		},
	}

	gcsDestination := &translatepb.GcsDestination{
		OutputUriPrefix: gcsOutputURI,
	}
	outputConfig := &translatepb.OutputConfig{
		Destination: &translatepb.OutputConfig_GcsDestination{
			GcsDestination: gcsDestination,
		},
	}

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating TranslationClient: %w", err)
	}
	defer client.Close()

	req := &translatepb.BatchTranslateTextRequest{
		Parent:              parent,
		SourceLanguageCode:  sourceLanguageCode,
		TargetLanguageCodes: targetLanguageCodes,
		InputConfigs:        inputConfigs,
		OutputConfig:        outputConfig,
	}

	op, err := client.BatchTranslateText(ctx, req)
	if err != nil {
		return fmt.Errorf("batch translating text in project %q, location %q: %w", projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for batch translation operation in project %q, location %q: %w", projectID, locationID, err)
	}

	fmt.Fprintf(w, "Total characters: %d\n", resp.GetTotalCharacters())
	fmt.Fprintf(w, "Translated characters: %d\n", resp.GetTranslatedCharacters())

	return nil
}

// [END translate_v3_translationservice_batch_translate_text]