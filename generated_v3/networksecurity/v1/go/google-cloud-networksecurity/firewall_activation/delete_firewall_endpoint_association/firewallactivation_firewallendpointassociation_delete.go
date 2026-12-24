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

// [START networksecurity_v1_firewallactivation_firewallendpointassociation_delete]

import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// deleteFirewallEndpointAssociation deletes a Firewall Endpoint Association resource.
func deleteFirewallEndpointAssociation(ctx context.Context, w io.Writer, projectID string, locationID string, firewallEndpointAssociationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/firewallEndpointAssociations/%s", projectID, locationID, firewallEndpointAssociationID)

	client, err := networksecurity.NewFirewallActivationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewFirewallActivationClient failed: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.DeleteFirewallEndpointAssociationRequest{
		Name: name,
	}

	op, err := client.DeleteFirewallEndpointAssociation(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteFirewallEndpointAssociation failed: %w", err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("failed to wait for operation: %w", err)
	}

	fmt.Fprintf(w, "Deleted Firewall Endpoint Association: %s\n", name)
	return nil
}

// [END networksecurity_v1_firewallactivation_firewallendpointassociation_delete]