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

// [START retail_v2_controlservice_control_get]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
)

// getControl retrieves a retail control configuration using its resource name.
func getControl(ctx context.Context, w io.Writer, locationID string, catalogID string, controlID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/controls/%s", projectID, locationID, catalogID, controlID)

	client, err := retail.NewControlClient(ctx)
	if err != nil {
		return fmt.Errorf("creating control client: %w", err)
	}
	defer client.Close()

	req := &retailpb.GetControlRequest{
		Name: name,
	}

	resp, err := client.GetControl(ctx, req)
	if err != nil {
		return fmt.Errorf("getting control %q in project %q and location %q: %w", controlID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved control: %s\n", resp.GetName())

	return nil
}

// [END retail_v2_controlservice_control_get]