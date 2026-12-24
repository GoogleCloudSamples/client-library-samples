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

// [START eventarc_v1_eventarc_enrollment_delete]

import (
	"context"
	"fmt"
	"io"

	eventarc "cloud.google.com/go/eventarc/apiv1"
	"cloud.google.com/go/eventarc/apiv1/eventarcpb"
)

// deleteEnrollment deletes an Eventarc enrollment and waits for the operation to complete.
func deleteEnrollment(ctx context.Context, w io.Writer, projectID string, locationID string, enrollmentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/enrollments/%s", projectID, locationID, enrollmentID)

	client, err := eventarc.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Eventarc client: %w", err)
	}
	defer client.Close()

	req := &eventarcpb.DeleteEnrollmentRequest{
		Name: name,
	}

	op, err := client.DeleteEnrollment(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting enrollment %q in location %q and project %q: %w", enrollmentID, locationID, projectID, err)
	}

	deletedEnrollment, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for deletion of enrollment %q in location %q and project %q: %w", enrollmentID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted enrollment: %s\n", deletedEnrollment.GetName())

	return nil
}

// [END eventarc_v1_eventarc_enrollment_delete]