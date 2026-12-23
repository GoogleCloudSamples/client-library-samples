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

// [START bigqueryreservation_v1_reservationservice_reservationgroup_delete]

import (
	"context"
	"fmt"
	"io"

	reservation "cloud.google.com/go/bigquery/reservation/apiv1"
	"cloud.google.com/go/bigquery/reservation/apiv1/reservationpb"
)

// deleteReservationGroup deletes a BigQuery reservation group.
func deleteReservationGroup(ctx context.Context, w io.Writer, projectID string, locationID string, reservationGroupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/reservationGroups/%s", projectID, locationID, reservationGroupID)

	client, err := reservation.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &reservationpb.DeleteReservationGroupRequest{
		Name: name,
	}

	if err := client.DeleteReservationGroup(ctx, req); err != nil {
		return fmt.Errorf("deleting reservation group %q in location %q in project %q: %w", reservationGroupID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted reservation group: %s\n", name)

	return nil
}

// [END bigqueryreservation_v1_reservationservice_reservationgroup_delete]