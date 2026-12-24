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

// [START appengine_v1_firewall_ingressrule_create]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/appengine/apiv1"
	"cloud.google.com/go/appengine/apiv1/appenginepb"
)

// createIngressRule creates a firewall ingress rule for an App Engine application.
func createIngressRule(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("apps/%s", projectID)
	rule := &appenginepb.FirewallRule{
		Priority:    1000,
		Action:      appenginepb.FirewallRule_ALLOW,
		SourceRange: "198.51.100.0/24",
		Description: "Sample firewall rule allowing subnet traffic",
	}

	client, err := appengine.NewFirewallClient(ctx)
	if err != nil {
		return fmt.Errorf("creating FirewallClient: %w", err)
	}
	defer client.Close()

	req := &appenginepb.CreateIngressRuleRequest{
		Parent: parent,
		Rule:   rule,
	}

	res, err := client.CreateIngressRule(ctx, req)
	if err != nil {
		return fmt.Errorf("creating ingress rule in project %q: %w", projectID, err)
	}

	fmt.Fprintf(w, "Created firewall ingress rule with priority %d\n", res.GetPriority())

	return nil
}

// [END appengine_v1_firewall_ingressrule_create]