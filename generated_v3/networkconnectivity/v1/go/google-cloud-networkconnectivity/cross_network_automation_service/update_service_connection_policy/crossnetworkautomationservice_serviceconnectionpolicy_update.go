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

// [START networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionpolicy_update]

import (
	"context"
	"fmt"
	"io"

	networkconnectivity "cloud.google.com/go/networkconnectivity/apiv1"
	networkconnectivitypb "cloud.google.com/go/networkconnectivity/apiv1/networkconnectivitypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateServiceConnectionPolicy updates an existing service connection policy.
func updateServiceConnectionPolicy(ctx context.Context, w io.Writer, projectID string, locationID string, serviceConnectionPolicyID string) error {
	serviceConnectionPolicy := &networkconnectivitypb.ServiceConnectionPolicy{
		Name:        fmt.Sprintf("projects/%s/locations/%s/serviceConnectionPolicies/%s", projectID, locationID, serviceConnectionPolicyID),
		Description: "Updated service connection policy description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := networkconnectivity.NewCrossNetworkAutomationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCrossNetworkAutomationClient: %w", err)
	}
	defer client.Close()

	req := &networkconnectivitypb.UpdateServiceConnectionPolicyRequest{
		UpdateMask:              updateMask,
		ServiceConnectionPolicy: serviceConnectionPolicy,
	}

	op, err := client.UpdateServiceConnectionPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateServiceConnectionPolicy: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Updated service connection policy: %s\n", resp.GetName())
	return nil
}

// [END networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionpolicy_update]