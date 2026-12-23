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

// [START eventarc_v1_eventarc_enrollment_create]

import (
	"context"
	"fmt"
	"io"

	eventarc "cloud.google.com/go/eventarc/apiv1"
	eventarcpb "cloud.google.com/go/eventarc/apiv1/eventarcpb"
)

// createEnrollment creates an Eventarc enrollment that routes matched events to a pipeline.
func createEnrollment(ctx context.Context, w io.Writer, enrollmentID string, projectID string, locationID string, messageBusID string, pipelineID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	enrollment := &eventarcpb.Enrollment{
		CelMatch:    `message.type == "google.cloud.pubsub.topic.v1.messagePublished"`,
		MessageBus:  fmt.Sprintf("projects/%s/locations/%s/messageBuses/%s", projectID, locationID, messageBusID),
		Destination: fmt.Sprintf("projects/%s/locations/%s/pipelines/%s", projectID, locationID, pipelineID),
		DisplayName: "Sample Enrollment",
	}

	client, err := eventarc.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating eventarc client: %w", err)
	}
	defer client.Close()

	req := &eventarcpb.CreateEnrollmentRequest{
		Parent:       parent,
		Enrollment:   enrollment,
		EnrollmentId: enrollmentID,
	}

	op, err := client.CreateEnrollment(ctx, req)
	if err != nil {
		return fmt.Errorf("creating enrollment %q in project %q, location %q: %w", enrollmentID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for enrollment %q creation in project %q, location %q: %w", enrollmentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created enrollment: %s\n", resp.GetName())
	return nil
}

// [END eventarc_v1_eventarc_enrollment_create]