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

// [START storage_v2_storagecontrol_summarize_intelligence_findings]

import (
	"context"
	"errors"
	"fmt"
	"io"

	control "cloud.google.com/go/storage/control/apiv2"
	"cloud.google.com/go/storage/control/apiv2/controlpb"
	"google.golang.org/api/iterator"
)

// summarizeIntelligenceFindings summarizes intelligence findings for a project and location.
func summarizeIntelligenceFindings(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := control.NewStorageControlClient(ctx)
	if err != nil {
		return fmt.Errorf("creating storage control client: %w", err)
	}
	defer client.Close()

	req := &controlpb.SummarizeIntelligenceFindingsRequest{
		Parent: parent,
	}

	it := client.SummarizeIntelligenceFindings(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("summarizing intelligence findings in project %q, location %q: %w", projectID, locationID, err)
		}
		count++
		fmt.Fprintf(w, "Intelligence finding summary: %v\n", resp)
	}

	if count == 0 {
		fmt.Fprintln(w, "No intelligence findings found.")
	}

	return nil
}

// [END storage_v2_storagecontrol_summarize_intelligence_findings]