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

// [START networkconnectivity_v1beta_datatransferservice_multiclouddatatransferconfig_delete]

import (
	"context"
	"fmt"
	"io"

	networkconnectivity "cloud.google.com/go/networkconnectivity/apiv1beta"
	"cloud.google.com/go/networkconnectivity/apiv1beta/networkconnectivitypb"
)

// deleteMulticloudDataTransferConfig deletes a multicloud data transfer configuration.
func deleteMulticloudDataTransferConfig(ctx context.Context, w io.Writer, projectID string, locationID string, multicloudDataTransferConfigID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/multicloudDataTransferConfigs/%s", projectID, locationID, multicloudDataTransferConfigID)

	client, err := networkconnectivity.NewDataTransferClient(ctx)
	if err != nil {
		return fmt.Errorf("creating DataTransferClient: %w", err)
	}
	defer client.Close()

	req := &networkconnectivitypb.DeleteMulticloudDataTransferConfigRequest{
		Name: name,
	}

	op, err := client.DeleteMulticloudDataTransferConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting multicloud data transfer config %q in location %q for project %q: %w", multicloudDataTransferConfigID, locationID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for deletion of multicloud data transfer config %q in location %q for project %q: %w", multicloudDataTransferConfigID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted multicloud data transfer config: %s\n", name)

	return nil
}

// [END networkconnectivity_v1beta_datatransferservice_multiclouddatatransferconfig_delete]