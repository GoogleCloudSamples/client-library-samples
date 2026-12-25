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

// [START translate_v3_translationservice_glossary_create]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// createGlossary creates a bilingual glossary resource in Cloud Translation.
func createGlossary(ctx context.Context, w io.Writer, projectID string, locationID string, glossaryID string, gcsInputURI string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	glossary := &translatepb.Glossary{
		Name: fmt.Sprintf("%s/glossaries/%s", parent, glossaryID),
		Languages: &translatepb.Glossary_LanguagePair{
			LanguagePair: &translatepb.Glossary_LanguageCodePair{
				SourceLanguageCode: "en",
				TargetLanguageCode: "ja",
			},
		},
		InputConfig: &translatepb.GlossaryInputConfig{
			Source: &translatepb.GlossaryInputConfig_GcsSource{
				GcsSource: &translatepb.GcsSource{
					InputUri: gcsInputURI,
				},
			},
		},
	}

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating TranslationClient: %w", err)
	}
	defer client.Close()

	req := &translatepb.CreateGlossaryRequest{
		Parent:   parent,
		Glossary: glossary,
	}

	// CreateGlossary begins a long-running operation.
	op, err := client.CreateGlossary(ctx, req)
	if err != nil {
		return fmt.Errorf("creating glossary %q in location %q in project %q: %w", glossaryID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for glossary %q creation in location %q in project %q: %w", glossaryID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created glossary: %s\n", resp.GetName())

	return nil
}

// [END translate_v3_translationservice_glossary_create]