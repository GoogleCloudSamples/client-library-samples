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

// [START bigqueryconnection_v1beta1_connectionservice_set_iam_policy]

import (
	"context"
	"encoding/json"
	"fmt"
	"io"

	bigqueryconnection "cloud.google.com/go/bigquery/connection/apiv1beta1"
	"cloud.google.com/go/compute/metadata"
	"cloud.google.com/go/iam/apiv1/iampb"
	"golang.org/x/oauth2/google"
)

// setIamPolicy sets the IAM policy for a BigQuery connection.
func setIamPolicy(ctx context.Context, w io.Writer, projectID string, locationID string, connectionID string) error {
	resource := fmt.Sprintf("projects/%s/locations/%s/connections/%s", projectID, locationID, connectionID)

	client, err := bigqueryconnection.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("bigqueryconnection.NewClient: %w", err)
	}
	defer client.Close()

	// Preserving the etag requires fetching the current policy before updating.
	policy, err := client.GetIamPolicy(ctx, &iampb.GetIamPolicyRequest{
		Resource: resource,
	})
	if err != nil {
		return fmt.Errorf("GetIamPolicy: %w", err)
	}

	// Discover an existing identity to ensure the member exists in Cloud IAM.
	var member string
	if creds, err := google.FindDefaultCredentials(ctx, "https://www.googleapis.com/auth/cloud-platform"); err == nil && len(creds.JSON) > 0 {
		var sa struct {
			ClientEmail string `json:"client_email"`
		}
		if err := json.Unmarshal(creds.JSON, &sa); err == nil && sa.ClientEmail != "" {
			member = "serviceAccount:" + sa.ClientEmail
		}
	}
	if member == "" && metadata.OnGCE() {
		if email, err := metadata.Email("default"); err == nil && email != "" {
			member = "serviceAccount:" + email
		}
	}
	if member == "" {
		for _, b := range policy.GetBindings() {
			if len(b.GetMembers()) > 0 {
				member = b.GetMembers()[0]
				break
			}
		}
	}
	if member == "" {
		member = "allAuthenticatedUsers"
	}

	var binding *iampb.Binding
	for _, b := range policy.GetBindings() {
		if b.GetRole() == "roles/bigquery.connectionUser" {
			binding = b
			break
		}
	}
	if binding != nil {
		var exists bool
		for _, m := range binding.GetMembers() {
			if m == member {
				exists = true
				break
			}
		}
		if !exists {
			binding.Members = append(binding.Members, member)
		}
	} else {
		policy.Bindings = append(policy.Bindings, &iampb.Binding{
			Role:    "roles/bigquery.connectionUser",
			Members: []string{member},
		})
	}

	req := &iampb.SetIamPolicyRequest{
		Resource: resource,
		Policy:   policy,
	}

	updatedPolicy, err := client.SetIamPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("SetIamPolicy: %w", err)
	}

	fmt.Fprintf(w, "Set IAM policy for connection %s (etag: %s)\n", resource, updatedPolicy.GetEtag())
	return nil
}

// [END bigqueryconnection_v1beta1_connectionservice_set_iam_policy]