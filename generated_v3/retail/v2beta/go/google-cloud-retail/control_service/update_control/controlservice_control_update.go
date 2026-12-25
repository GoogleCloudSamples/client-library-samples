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

// [START retail_v2beta_controlservice_control_update]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	"cloud.google.com/go/retail/apiv2beta/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateControl updates the display name of an existing control.
func updateControl(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, controlID string) error {
	control := &retailpb.Control{
		Name:        fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/controls/%s", projectID, locationID, catalogID, controlID),
		DisplayName: "Updated Display Name",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := retail.NewControlClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ControlClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.UpdateControlRequest{
		Control:    control,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateControl(ctx, req)
	if err != nil {
		return fmt.Errorf("updating control %q in catalog %q (project %q, location %q): %w", controlID, catalogID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated control: %s\n", resp.GetName())

	return nil
}

// [END retail_v2beta_controlservice_control_update]