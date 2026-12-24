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

// [START contactcenterinsights_v1_contactcenterinsights_phrasematcher_delete]

import (
	"context"
	"fmt"
	"io"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
)

// deletePhraseMatcher deletes a phrase matcher by its resource name.
func deletePhraseMatcher(ctx context.Context, w io.Writer, projectID string, locationID string, phraseMatcherID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/phraseMatchers/%s", projectID, locationID, phraseMatcherID)

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.DeletePhraseMatcherRequest{
		Name: name,
	}

	if err := client.DeletePhraseMatcher(ctx, req); err != nil {
		return fmt.Errorf("DeletePhraseMatcher: %w", err)
	}

	fmt.Fprintf(w, "Deleted phrase matcher: %s\n", name)
	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_phrasematcher_delete]