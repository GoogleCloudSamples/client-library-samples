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

// [START networkconnectivity_v1_crossnetworkautomationservice_serviceconnectiontoken_delete]

import (
	"context"
	"fmt"
	"io"

	networkconnectivity "cloud.google.com/go/networkconnectivity/apiv1"
	networkconnectivitypb "cloud.google.com/go/networkconnectivity/apiv1/networkconnectivitypb"
)

// deleteServiceConnectionToken deletes a service connection token.
func deleteServiceConnectionToken(ctx context.Context, w io.Writer, projectID string, locationID string, serviceConnectionTokenID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/serviceConnectionTokens/%s", projectID, locationID, serviceConnectionTokenID)

	client, err := networkconnectivity.NewCrossNetworkAutomationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CrossNetworkAutomationClient: %w", err)
	}
	defer client.Close()

	req := &networkconnectivitypb.DeleteServiceConnectionTokenRequest{
		Name: name,
	}

	op, err := client.DeleteServiceConnectionToken(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting service connection token %q in location %q in project %q: %w", serviceConnectionTokenID, locationID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for service connection token deletion %q in location %q in project %q: %w", serviceConnectionTokenID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted service connection token: %s\n", name)

	return nil
}

// [END networkconnectivity_v1_crossnetworkautomationservice_serviceconnectiontoken_delete]