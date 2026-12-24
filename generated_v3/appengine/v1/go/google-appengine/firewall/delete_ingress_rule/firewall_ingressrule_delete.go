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

// [START appengine_v1_firewall_ingressrule_delete]

import (
	"context"
	"fmt"
	"io"

	appengine "cloud.google.com/go/appengine/apiv1"
	"cloud.google.com/go/appengine/apiv1/appenginepb"
)

// deleteIngressRule deletes an existing ingress rule from an App Engine firewall.
func deleteIngressRule(ctx context.Context, w io.Writer, projectID string, ingressRuleID string) error {
	client, err := appengine.NewFirewallClient(ctx)
	if err != nil {
		return fmt.Errorf("creating FirewallClient: %w", err)
	}
	defer client.Close()

	req := &appenginepb.DeleteIngressRuleRequest{
		Name: fmt.Sprintf("apps/%s/firewall/ingressRules/%s", projectID, ingressRuleID),
	}

	if err := client.DeleteIngressRule(ctx, req); err != nil {
		return fmt.Errorf("deleting ingress rule %q in project %q: %w", ingressRuleID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted ingress rule: %s\n", ingressRuleID)
	return nil
}

// [END appengine_v1_firewall_ingressrule_delete]