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

// [START translate_v3_translationservice_detect_language]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// detectLanguage detects the language of the provided text content.
func detectLanguage(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	content := "Hello, world!"

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating TranslationClient: %w", err)
	}
	defer client.Close()

	req := &translatepb.DetectLanguageRequest{
		Parent: parent,
		Source: &translatepb.DetectLanguageRequest_Content{
			Content: content,
		},
		MimeType: "text/plain",
	}

	resp, err := client.DetectLanguage(ctx, req)
	if err != nil {
		return fmt.Errorf("detecting language in project %q, location %q: %w", projectID, locationID, err)
	}

	for _, language := range resp.GetLanguages() {
		fmt.Fprintf(w, "Detected language code: %s, confidence: %f\n", language.GetLanguageCode(), language.GetConfidence())
	}

	return nil
}

// [END translate_v3_translationservice_detect_language]