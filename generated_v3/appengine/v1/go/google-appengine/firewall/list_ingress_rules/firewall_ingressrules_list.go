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

// [START appengine_v1_firewall_ingressrules_list]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/appengine/apiv1"
	"cloud.google.com/go/appengine/apiv1/appenginepb"
	"google.golang.org/api/iterator"
)

// listIngressRules lists firewall ingress rules for an App Engine application.
func listIngressRules(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("apps/%s", projectID)

	client, err := appengine.NewFirewallClient(ctx)
	if err != nil {
		return fmt.Errorf("creating FirewallClient: %w", err)
	}
	defer client.Close()

	req := &appenginepb.ListIngressRulesRequest{
		Parent: parent,
	}

	it := client.ListIngressRules(ctx, req)
	for {
		rule, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing ingress rules for parent %q in project %q: %w", parent, projectID, err)
		}
		fmt.Fprintf(w, "Rule: priority=%d, action=%s, source_range=%q, description=%q\n",
			rule.GetPriority(),
			rule.GetAction(),
			rule.GetSourceRange(),
			rule.GetDescription(),
		)
	}

	return nil
}

// [END appengine_v1_firewall_ingressrules_list]