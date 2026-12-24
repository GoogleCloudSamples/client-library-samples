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

// [START retail_v2beta_controlservice_controls_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	retailpb "cloud.google.com/go/retail/apiv2beta/retailpb"
	"google.golang.org/api/iterator"
)

// listControls lists the controls associated with a catalog.
func listControls(ctx context.Context, w io.Writer, locationID string, catalogID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)

	client, err := retail.NewControlClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ControlClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.ListControlsRequest{
		Parent: parent,
	}

	it := client.ListControls(ctx, req)
	for {
		control, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing controls for catalog %q in location %q in project %q: %w", catalogID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Control: %s, Display Name: %s\n", control.GetName(), control.GetDisplayName())
	}

	return nil
}

// [END retail_v2beta_controlservice_controls_list]