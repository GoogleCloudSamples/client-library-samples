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

// [START jobs_v4beta1_eventservice_clientevent_create]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4beta1"
	"cloud.google.com/go/talent/apiv4beta1/talentpb"
	"google.golang.org/protobuf/types/known/timestamppb"
)

// createClientEvent records an event that occurred on the client side, such as a job impression.
func createClientEvent(ctx context.Context, w io.Writer, projectID string, tenantID string, jobID string) error {
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)
	clientEvent := &talentpb.ClientEvent{
		EventId:    "example-event-id",
		RequestId:  "example-request-id",
		CreateTime: timestamppb.Now(),
		Event: &talentpb.ClientEvent_JobEvent{
			JobEvent: &talentpb.JobEvent{
				Type: talentpb.JobEvent_VIEW,
				Jobs: []string{
					fmt.Sprintf("projects/%s/tenants/%s/jobs/%s", projectID, tenantID, jobID),
				},
			},
		},
	}

	client, err := talent.NewEventClient(ctx)
	if err != nil {
		return fmt.Errorf("creating EventClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.CreateClientEventRequest{
		Parent:      parent,
		ClientEvent: clientEvent,
	}

	resp, err := client.CreateClientEvent(ctx, req)
	if err != nil {
		return fmt.Errorf("creating client event for job %q in tenant %q (project %q): %w", jobID, tenantID, projectID, err)
	}

	fmt.Fprintf(w, "Created client event: %s\n", resp.GetEventId())

	return nil
}

// [END jobs_v4beta1_eventservice_clientevent_create]