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

// [START datalineage_v1_lineage_lineageevent_delete]

import (
	"context"
	"fmt"
	"io"

	lineage "cloud.google.com/go/datacatalog/lineage/apiv1"
	lineagepb "cloud.google.com/go/datacatalog/lineage/apiv1/lineagepb"
)

// Use the DeleteLineageEvent method.
func deleteLineageEvent(ctx context.Context, w io.Writer, projectID string, locationID string, processID string, runID string, lineageEventID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/processes/%s/runs/%s/lineageEvents/%s", projectID, locationID, processID, runID, lineageEventID)

	client, err := lineage.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Client: %w", err)
	}
	defer client.Close()

	req := &lineagepb.DeleteLineageEventRequest{
		Name: name,
	}

	if err := client.DeleteLineageEvent(ctx, req); err != nil {
		return fmt.Errorf("deleting lineage event %q in project %q, location %q: %w", lineageEventID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted lineage event: %s\n", name)
	return nil
}

// [END datalineage_v1_lineage_lineageevent_delete]