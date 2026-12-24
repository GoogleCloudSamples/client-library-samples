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

// [START bigqueryreservation_v1_reservationservice_assignment_update]

import (
	"context"
	"fmt"
	"io"

	bigqueryreservation "cloud.google.com/go/bigquery/reservation/apiv1"
	"cloud.google.com/go/bigquery/reservation/apiv1/reservationpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateAssignment updates the priority of an existing assignment in a BigQuery reservation.
func updateAssignment(ctx context.Context, w io.Writer, projectID string, locationID string, reservationID string, assignmentID string) error {
	assignment := &reservationpb.Assignment{
		Name:       fmt.Sprintf("projects/%s/locations/%s/reservations/%s/assignments/%s", projectID, locationID, reservationID, assignmentID),
		Precedence: 100,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"precedence"},
	}

	client, err := bigqueryreservation.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &reservationpb.UpdateAssignmentRequest{
		Assignment: assignment,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateAssignment(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateAssignment failed: %w", err)
	}

	fmt.Fprintf(w, "Updated assignment: %s\n", resp.GetName())
	return nil
}

// [END bigqueryreservation_v1_reservationservice_assignment_update]