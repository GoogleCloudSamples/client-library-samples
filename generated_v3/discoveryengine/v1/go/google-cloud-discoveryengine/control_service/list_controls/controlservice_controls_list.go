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

// [START discoveryengine_v1_controlservice_controls_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	"cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
	"google.golang.org/api/iterator"
)

// listControls lists controls for a Discovery Engine data store.
func listControls(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s", projectID, locationID, dataStoreID)

	client, err := discoveryengine.NewControlClient(ctx)
	if err != nil {
		return fmt.Errorf("NewControlClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListControlsRequest{
		Parent: parent,
	}

	it := client.ListControls(ctx, req)
	for {
		resp, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("ListControls: %w", err)
		}
		fmt.Fprintf(w, "Control: %s (Display Name: %s)\n", resp.GetName(), resp.GetDisplayName())
	}

	return nil
}

// [END discoveryengine_v1_controlservice_controls_list]
