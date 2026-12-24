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

// [START discoveryengine_v1alpha_controlservice_control_delete]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// deleteControl deletes an existing control in a Discovery Engine data store.
func deleteControl(ctx context.Context, w io.Writer, locationID string, dataStoreID string, controlID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/collections/default_collection/dataStores/%s/controls/%s", projectID, locationID, dataStoreID, controlID)

	client, err := discoveryengine.NewControlClient(ctx)
	if err != nil {
		return fmt.Errorf("NewControlClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.DeleteControlRequest{
		Name: name,
	}

	if err := client.DeleteControl(ctx, req); err != nil {
		return fmt.Errorf("DeleteControl: %w", err)
	}

	fmt.Fprintf(w, "Deleted control: %s\n", name)

	return nil
}

// [END discoveryengine_v1alpha_controlservice_control_delete]