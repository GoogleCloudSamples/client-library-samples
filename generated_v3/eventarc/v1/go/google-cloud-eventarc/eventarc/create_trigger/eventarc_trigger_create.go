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

// [START eventarc_v1_eventarc_trigger_create]

import (
	"context"
	"fmt"
	"io"

	eventarc "cloud.google.com/go/eventarc/apiv1"
	"cloud.google.com/go/eventarc/apiv1/eventarcpb"
)

// Use the CreateTrigger method.
func createTrigger(ctx context.Context, w io.Writer, triggerID string, projectID string, locationID string, destinationServiceID string) error {
	client, err := eventarc.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	trigger := &eventarcpb.Trigger{
		Name: fmt.Sprintf("projects/%s/locations/%s/triggers/%s", projectID, locationID, triggerID),
		EventFilters: []*eventarcpb.EventFilter{
			{
				Attribute: "type",
				Value:     "google.cloud.pubsub.topic.v1.messagePublished",
			},
		},
		Destination: &eventarcpb.Destination{
			Descriptor_: &eventarcpb.Destination_CloudRun{
				CloudRun: &eventarcpb.CloudRun{
					Service: destinationServiceID,
					Region:  locationID,
				},
			},
		},
	}

	req := &eventarcpb.CreateTriggerRequest{
		Parent:    parent,
		Trigger:   trigger,
		TriggerId: triggerID,
	}

	op, err := client.CreateTrigger(ctx, req)
	if err != nil {
		return fmt.Errorf("creating trigger %q in project %q and location %q: %w", triggerID, projectID, locationID, err)
	}

	createdTrigger, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for trigger %q creation in project %q and location %q: %w", triggerID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created trigger: %s\n", createdTrigger.GetName())
	return nil
}

// [END eventarc_v1_eventarc_trigger_create]