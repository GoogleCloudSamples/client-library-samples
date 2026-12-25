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

// [START jobs_v4beta1_jobservice_jobs_batchdelete]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4beta1"
	"cloud.google.com/go/talent/apiv4beta1/talentpb"
)

// batchDeleteJobs deletes multiple jobs matching a filter in the specified tenant and company.
func batchDeleteJobs(ctx context.Context, w io.Writer, projectID string, tenantID string, companyID string) error {
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)
	filter := fmt.Sprintf(`companyName = "projects/%s/tenants/%s/companies/%s" AND requisitionId = "requisition123"`, projectID, tenantID, companyID)

	client, err := talent.NewJobClient(ctx)
	if err != nil {
		return fmt.Errorf("creating JobClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.BatchDeleteJobsRequest{
		Parent: parent,
		Filter: filter,
	}

	if err := client.BatchDeleteJobs(ctx, req); err != nil {
		return fmt.Errorf("batch deleting jobs for company %q in project %q: %w", companyID, projectID, err)
	}

	fmt.Fprintf(w, "Batch deleted jobs matching filter: %s\n", filter)

	return nil
}

// [END jobs_v4beta1_jobservice_jobs_batchdelete]