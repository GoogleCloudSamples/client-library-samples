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

// [START datalineage_v1_lineage_lineageevents_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	lineage "cloud.google.com/go/datacatalog/lineage/apiv1"
	lineagepb "cloud.google.com/go/datacatalog/lineage/apiv1/lineagepb"
	"google.golang.org/api/iterator"
)

// listLineageEvents retrieves and displays lineage events for a specified run.
func listLineageEvents(ctx context.Context, w io.Writer, projectID string, locationID string, processID string, runID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/processes/%s/runs/%s", projectID, locationID, processID, runID)

	client, err := lineage.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating lineage client: %w", err)
	}
	defer client.Close()

	req := &lineagepb.ListLineageEventsRequest{
		Parent: parent,
	}

	it := client.ListLineageEvents(ctx, req)
	for {
		event, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing lineage events for run %q in process %q (project %q, location %q): %w", runID, processID, projectID, locationID, err)
		}

		fmt.Fprintf(w, "Lineage event: %s\n", event.GetName())
	}

	return nil
}

// [END datalineage_v1_lineage_lineageevents_list]