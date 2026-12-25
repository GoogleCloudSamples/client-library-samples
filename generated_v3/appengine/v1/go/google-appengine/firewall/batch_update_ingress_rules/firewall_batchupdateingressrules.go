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

// [START appengine_v1_firewall_ingressrules_batchupdate]

import (
	"context"
	"fmt"
	"io"

	appengine "cloud.google.com/go/appengine/apiv1"
	appenginepb "cloud.google.com/go/appengine/apiv1/appenginepb"
)

// batchUpdateIngressRules replaces the firewall ruleset for an App Engine application.
func batchUpdateIngressRules(ctx context.Context, w io.Writer, projectID string) error {
	name := fmt.Sprintf("apps/%s/firewall/ingressRules", projectID)

	// BatchUpdateIngressRules replaces the entire ruleset. Existing rules omitted from
	// this list are removed.
	ingressRules := []*appenginepb.FirewallRule{
		{
			Priority:    1000,
			Action:      appenginepb.FirewallRule_ALLOW,
			SourceRange: "192.0.2.0/24",
			Description: "Allow traffic from sample subnet",
		},
	}

	client, err := appengine.NewFirewallClient(ctx)
	if err != nil {
		return fmt.Errorf("creating firewall client in project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &appenginepb.BatchUpdateIngressRulesRequest{
		Name:         name,
		IngressRules: ingressRules,
	}

	resp, err := client.BatchUpdateIngressRules(ctx, req)
	if err != nil {
		return fmt.Errorf("updating ingress rules %q in project %q: %w", name, projectID, err)
	}

	fmt.Fprintf(w, "Updated %d ingress rules in project %q\n", len(resp.GetIngressRules()), projectID)
	for _, rule := range resp.GetIngressRules() {
		fmt.Fprintf(w, "- Priority: %d, Action: %s, SourceRange: %s\n", rule.GetPriority(), rule.GetAction(), rule.GetSourceRange())
	}

	return nil
}

// [END appengine_v1_firewall_ingressrules_batchupdate]