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

// [START jobs_v4_completion_complete_query]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4"
	"cloud.google.com/go/talent/apiv4/talentpb"
)

// completeQuery autocompletes job titles or company names for a query prefix.
func completeQuery(ctx context.Context, w io.Writer, projectID string, tenantID string) error {
	var pageSize int32 = 5
	query := "soft"
	tenant := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)

	client, err := talent.NewCompletionClient(ctx)
	if err != nil {
		return fmt.Errorf("creating completion client: %w", err)
	}
	defer client.Close()

	req := &talentpb.CompleteQueryRequest{
		Tenant:   tenant,
		Query:    query,
		PageSize: pageSize,
	}

	resp, err := client.CompleteQuery(ctx, req)
	if err != nil {
		return fmt.Errorf("completing query for tenant %q in project %q: %w", tenantID, projectID, err)
	}

	for _, result := range resp.GetCompletionResults() {
		fmt.Fprintf(w, "Suggestion: %s\n", result.GetSuggestion())
	}

	return nil
}

// [END jobs_v4_completion_complete_query]