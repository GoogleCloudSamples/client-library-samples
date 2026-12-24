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

// [START artifactregistry_v1_artifactregistry_rule_delete]

import (
	"context"
	"fmt"
	"io"

	artifactregistry "cloud.google.com/go/artifactregistry/apiv1"
	"cloud.google.com/go/artifactregistry/apiv1/artifactregistrypb"
)

// Use the DeleteRule method.
func deleteRule(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, ruleID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/rules/%s", projectID, locationID, repositoryID, ruleID)

	client, err := artifactregistry.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &artifactregistrypb.DeleteRuleRequest{
		Name: name,
	}

	if err := client.DeleteRule(ctx, req); err != nil {
		return fmt.Errorf("deleting rule %q in repository %q, location %q, project %q: %w", ruleID, repositoryID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted rule: %s\n", name)

	return nil
}

// [END artifactregistry_v1_artifactregistry_rule_delete]