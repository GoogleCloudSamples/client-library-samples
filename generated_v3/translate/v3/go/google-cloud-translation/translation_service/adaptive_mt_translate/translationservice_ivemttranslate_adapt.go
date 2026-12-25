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

// [START translate_v3_translationservice_adaptive_mt_translate]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// adaptiveMtTranslate translates input text using an Adaptive MT dataset.
func adaptiveMtTranslate(ctx context.Context, w io.Writer, locationID string, projectID string, datasetID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	dataset := fmt.Sprintf("projects/%s/locations/%s/adaptiveMtDatasets/%s", projectID, locationID, datasetID)
	content := []string{"Sample text to translate."}

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewTranslationClient failed: %w", err)
	}
	defer client.Close()

	req := &translatepb.AdaptiveMtTranslateRequest{
		Parent:  parent,
		Dataset: dataset,
		Content: content,
	}

	resp, err := client.AdaptiveMtTranslate(ctx, req)
	if err != nil {
		return fmt.Errorf("AdaptiveMtTranslate failed: %w", err)
	}

	for _, translation := range resp.GetTranslations() {
		fmt.Fprintf(w, "Translated text: %s\n", translation.GetTranslatedText())
	}

	return nil
}

// [END translate_v3_translationservice_adaptive_mt_translate]