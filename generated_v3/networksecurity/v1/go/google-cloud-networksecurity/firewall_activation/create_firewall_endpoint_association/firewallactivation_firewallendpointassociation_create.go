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

// [START networksecurity_v1_firewallactivation_firewallendpointassociation_create]
import (
	"context"
	"fmt"
	"io"

	networksecurity "cloud.google.com/go/networksecurity/apiv1"
	networksecuritypb "cloud.google.com/go/networksecurity/apiv1/networksecuritypb"
)

// createFirewallEndpointAssociation creates a firewall endpoint association for a VPC network.
func createFirewallEndpointAssociation(ctx context.Context, w io.Writer, projectID string, locationID string, firewallEndpointAssociationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	firewallEndpointAssociation := &networksecuritypb.FirewallEndpointAssociation{
		Network:          fmt.Sprintf("projects/%s/global/networks/%s", projectID, "example-network"),
		FirewallEndpoint: fmt.Sprintf("projects/%s/locations/%s/firewallEndpoints/%s", projectID, locationID, "example-firewall-endpoint"),
	}

	client, err := networksecurity.NewFirewallActivationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewFirewallActivationClient: %w", err)
	}
	defer client.Close()

	req := &networksecuritypb.CreateFirewallEndpointAssociationRequest{
		Parent:                        parent,
		FirewallEndpointAssociationId: firewallEndpointAssociationID,
		FirewallEndpointAssociation:   firewallEndpointAssociation,
	}

	op, err := client.CreateFirewallEndpointAssociation(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateFirewallEndpointAssociation: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Created firewall endpoint association: %s\n", resp.GetName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", resp.GetCreateTime().AsTime())
	}
	fmt.Fprintf(w, "Firewall Endpoint: %s\n", resp.GetFirewallEndpoint())
	fmt.Fprintf(w, "Network: %s\n", resp.GetNetwork())
	fmt.Fprintf(w, "State: %s\n", resp.GetState())
	return nil
}

// [END networksecurity_v1_firewallactivation_firewallendpointassociation_create]