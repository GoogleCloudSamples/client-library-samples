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

// [START eventarc_v1_eventarc_trigger_update]

import (
	"context"
	"fmt"
	"io"

	eventarc "cloud.google.com/go/eventarc/apiv1"
	"cloud.google.com/go/eventarc/apiv1/eventarcpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateTrigger updates an existing Eventarc trigger.
func updateTrigger(ctx context.Context, w io.Writer, projectID string, locationID string, triggerID string) error {
	trigger := &eventarcpb.Trigger{
		Name: fmt.Sprintf("projects/%s/locations/%s/triggers/%s", projectID, locationID, triggerID),
		Labels: map[string]string{
			"updated": "true",
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"labels"},
	}

	client, err := eventarc.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Eventarc client: %w", err)
	}
	defer client.Close()

	req := &eventarcpb.UpdateTriggerRequest{
		Trigger:    trigger,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateTrigger(ctx, req)
	if err != nil {
		return fmt.Errorf("updating trigger %q in location %q in project %q: %w", triggerID, locationID, projectID, err)
	}

	updatedTrigger, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for trigger %q update in location %q in project %q: %w", triggerID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated trigger: %s\n", updatedTrigger.GetName())
	return nil
}

// [END eventarc_v1_eventarc_trigger_update]