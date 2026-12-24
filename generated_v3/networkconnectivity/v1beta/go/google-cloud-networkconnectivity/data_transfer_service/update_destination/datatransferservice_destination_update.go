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

// [START networkconnectivity_v1beta_datatransferservice_destination_update]

import (
	"context"
	"fmt"
	"io"

	networkconnectivity "cloud.google.com/go/networkconnectivity/apiv1beta"
	networkconnectivitypb "cloud.google.com/go/networkconnectivity/apiv1beta/networkconnectivitypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateDestination updates the configuration of an existing data transfer destination.
func updateDestination(ctx context.Context, w io.Writer, projectID string, locationID string, multicloudDataTransferConfigID string, destinationID string) error {
	destinationName := fmt.Sprintf("projects/%s/locations/%s/multicloudDataTransferConfigs/%s/destinations/%s", projectID, locationID, multicloudDataTransferConfigID, destinationID)
	destination := &networkconnectivitypb.Destination{
		Name:        destinationName,
		Description: "Updated destination description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := networkconnectivity.NewDataTransferClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataTransferClient failed: %w", err)
	}
	defer client.Close()

	req := &networkconnectivitypb.UpdateDestinationRequest{
		Destination: destination,
		UpdateMask:  updateMask,
	}

	op, err := client.UpdateDestination(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateDestination failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated destination: %s\n", resp.GetName())
	return nil
}

// [END networkconnectivity_v1beta_datatransferservice_destination_update]