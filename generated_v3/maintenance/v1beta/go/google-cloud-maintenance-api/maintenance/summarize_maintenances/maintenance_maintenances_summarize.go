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

// [START maintenance_v1beta_maintenance_summarize_maintenances]

import (
	"context"
	"errors"
	"fmt"
	"io"

	api "cloud.google.com/go/maintenance/api/apiv1beta"
	"cloud.google.com/go/maintenance/api/apiv1beta/apipb"
	"google.golang.org/api/iterator"
)

// summarizeMaintenances retrieves a summary of maintenance events for a project and location.
func summarizeMaintenances(ctx context.Context, w io.Writer, locationID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := api.NewMaintenanceClient(ctx)
	if err != nil {
		return fmt.Errorf("creating maintenance client: %w", err)
	}
	defer client.Close()

	req := &apipb.SummarizeMaintenancesRequest{
		Parent: parent,
	}

	it := client.SummarizeMaintenances(ctx, req)
	for {
		resp, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("summarizing maintenances in project %q, location %q: %w", projectID, locationID, err)
		}

		fmt.Fprintf(w, "Maintenance summary: %s, Title: %s\n", resp.GetMaintenanceName(), resp.GetTitle())
	}

	return nil
}

// [END maintenance_v1beta_maintenance_summarize_maintenances]