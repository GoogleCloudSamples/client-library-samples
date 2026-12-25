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

// [START networkconnectivity_v1beta_datatransferservice_multiclouddatatransfersupportedservice_get]

import (
	"context"
	"fmt"
	"io"

	networkconnectivity "cloud.google.com/go/networkconnectivity/apiv1beta"
	networkconnectivitypb "cloud.google.com/go/networkconnectivity/apiv1beta/networkconnectivitypb"
)

// getMulticloudDataTransferSupportedService retrieves details about a supported service for multicloud data transfer.
func getMulticloudDataTransferSupportedService(ctx context.Context, w io.Writer, projectID string, locationID string, multicloudDataTransferSupportedServiceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/multicloudDataTransferSupportedServices/%s", projectID, locationID, multicloudDataTransferSupportedServiceID)

	client, err := networkconnectivity.NewDataTransferClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataTransferClient: %w", err)
	}
	defer client.Close()

	req := &networkconnectivitypb.GetMulticloudDataTransferSupportedServiceRequest{
		Name: name,
	}

	resp, err := client.GetMulticloudDataTransferSupportedService(ctx, req)
	if err != nil {
		return fmt.Errorf("GetMulticloudDataTransferSupportedService: %w", err)
	}

	fmt.Fprintf(w, "Retrieved supported service: %s\n", resp.GetName())
	return nil
}

// [END networkconnectivity_v1beta_datatransferservice_multiclouddatatransfersupportedservice_get]