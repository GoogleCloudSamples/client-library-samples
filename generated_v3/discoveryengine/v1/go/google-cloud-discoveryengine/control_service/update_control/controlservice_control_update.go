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

// [START discoveryengine_v1_controlservice_control_update]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	"cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateControl updates the display name of an existing control in Discovery Engine.
func updateControl(ctx context.Context, w io.Writer, projectID string, locationID string, engineID string, controlID string) error {
	control := &discoveryenginepb.Control{
		Name:        fmt.Sprintf("projects/%s/locations/%s/collections/default_collection/engines/%s/controls/%s", projectID, locationID, engineID, controlID),
		DisplayName: "Updated Display Name",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := discoveryengine.NewControlClient(ctx)
	if err != nil {
		return fmt.Errorf("NewControlClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.UpdateControlRequest{
		Control:    control,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateControl(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateControl failed: %w", err)
	}

	fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
	fmt.Fprintf(w, "Updated control: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1_controlservice_control_update]
