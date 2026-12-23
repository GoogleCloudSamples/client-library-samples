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

// [START bigqueryreservation_v1_reservationservice_allassignments_search]

import (
	"context"
	"errors"
	"fmt"
	"io"

	reservation "cloud.google.com/go/bigquery/reservation/apiv1"
	"cloud.google.com/go/bigquery/reservation/apiv1/reservationpb"
	"google.golang.org/api/iterator"
)

// searchAllAssignments finds BigQuery reservation assignments matching the search query.
func searchAllAssignments(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	query := fmt.Sprintf("assignee=projects/%s", projectID)

	client, err := reservation.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating reservation client: %w", err)
	}
	defer client.Close()

	req := &reservationpb.SearchAllAssignmentsRequest{
		Parent: parent,
		Query:  query,
	}

	it := client.SearchAllAssignments(ctx, req)
	for {
		assignment, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("searching assignments in project %q, location %q: %w", projectID, locationID, err)
		}
		fmt.Fprintf(w, "Assignment: %s (JobType: %s, Assignee: %s)\n", assignment.GetName(), assignment.GetJobType(), assignment.GetAssignee())
	}

	return nil
}

// [END bigqueryreservation_v1_reservationservice_allassignments_search]