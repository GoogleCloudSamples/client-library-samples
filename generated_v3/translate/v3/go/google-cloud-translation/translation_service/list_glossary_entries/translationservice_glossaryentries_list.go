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

// [START translate_v3_translationservice_glossaryentries_list]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
	"google.golang.org/api/iterator"
)

// listGlossaryEntries retrieves all entries in a glossary.
func listGlossaryEntries(ctx context.Context, w io.Writer, projectID string, locationID string, glossaryID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/glossaries/%s", projectID, locationID, glossaryID)

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating TranslationClient: %w", err)
	}
	defer client.Close()

	req := &translatepb.ListGlossaryEntriesRequest{
		Parent: parent,
	}

	it := client.ListGlossaryEntries(ctx, req)
	for {
		entry, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing glossary entries for %q in location %q in project %q: %w", glossaryID, locationID, projectID, err)
		}

		fmt.Fprintf(w, "Glossary entry: %s\n", entry.GetName())
	}

	return nil
}

// [END translate_v3_translationservice_glossaryentries_list]