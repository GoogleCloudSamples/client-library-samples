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

// [START translate_v3_translationservice_glossaryentry_get]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// getGlossaryEntry retrieves an entry from a translation glossary.
func getGlossaryEntry(ctx context.Context, w io.Writer, projectID string, locationID string, glossaryID string, glossaryEntryID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/glossaries/%s/glossaryEntries/%s", projectID, locationID, glossaryID, glossaryEntryID)

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating TranslationClient: %w", err)
	}
	defer client.Close()

	req := &translatepb.GetGlossaryEntryRequest{
		Name: name,
	}

	entry, err := client.GetGlossaryEntry(ctx, req)
	if err != nil {
		return fmt.Errorf("getting glossary entry %q in glossary %q for project %q (location %q): %w", glossaryEntryID, glossaryID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved glossary entry: %s\n", entry.GetName())

	return nil
}

// [END translate_v3_translationservice_glossaryentry_get]