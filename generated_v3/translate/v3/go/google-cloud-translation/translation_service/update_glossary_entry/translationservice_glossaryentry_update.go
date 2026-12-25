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

// [START translate_v3_translationservice_glossaryentry_update]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// Use the UpdateGlossaryEntry method.
func updateGlossaryEntry(ctx context.Context, w io.Writer, projectID string, locationID string, glossaryID string, glossaryEntryID string) error {
	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating translation client: %w", err)
	}
	defer client.Close()

	entryName := fmt.Sprintf("projects/%s/locations/%s/glossaries/%s/glossaryEntries/%s", projectID, locationID, glossaryID, glossaryEntryID)

	// Fetch the existing entry because UpdateGlossaryEntry performs a full replacement.
	glossaryEntry, err := client.GetGlossaryEntry(ctx, &translatepb.GetGlossaryEntryRequest{
		Name: entryName,
	})
	if err != nil {
		return fmt.Errorf("getting glossary entry %q in glossary %q in location %q in project %q: %w", glossaryEntryID, glossaryID, locationID, projectID, err)
	}

	// Update the description of the retrieved glossary entry.
	glossaryEntry.Description = "Updated glossary entry description"

	req := &translatepb.UpdateGlossaryEntryRequest{
		GlossaryEntry: glossaryEntry,
	}

	updatedEntry, err := client.UpdateGlossaryEntry(ctx, req)
	if err != nil {
		return fmt.Errorf("updating glossary entry %q in glossary %q in location %q in project %q: %w", glossaryEntryID, glossaryID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated glossary entry: %s\n", updatedEntry.GetName())
	return nil
}

// [END translate_v3_translationservice_glossaryentry_update]