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

// [START bigqueryreservation_v1_reservationservice_reservationgroup_get]

import (
	"context"
	"fmt"
	"io"

	bigqueryreservation "cloud.google.com/go/bigquery/reservation/apiv1"
	"cloud.google.com/go/bigquery/reservation/apiv1/reservationpb"
)

// getReservationGroup retrieves a BigQuery reservation group by name.
func getReservationGroup(ctx context.Context, w io.Writer, projectID string, locationID string, reservationGroupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/reservationGroups/%s", projectID, locationID, reservationGroupID)

	client, err := bigqueryreservation.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	req := &reservationpb.GetReservationGroupRequest{
		Name: name,
	}

	resp, err := client.GetReservationGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("GetReservationGroup: %w", err)
	}

	fmt.Fprintf(w, "Retrieved reservation group: %s\n", resp.GetName())

	return nil
}

// [END bigqueryreservation_v1_reservationservice_reservationgroup_get]