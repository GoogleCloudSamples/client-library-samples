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

// [START jobs_v4beta1_companyservice_company_delete]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4beta1"
	talentpb "cloud.google.com/go/talent/apiv4beta1/talentpb"
)

// deleteCompany deletes an existing company entity from Cloud Talent Solution.
func deleteCompany(ctx context.Context, w io.Writer, projectID string, tenantID string, companyID string) error {
	name := fmt.Sprintf("projects/%s/tenants/%s/companies/%s", projectID, tenantID, companyID)

	client, err := talent.NewCompanyClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CompanyClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.DeleteCompanyRequest{
		Name: name,
	}

	if err := client.DeleteCompany(ctx, req); err != nil {
		return fmt.Errorf("deleting company %q in tenant %q and project %q: %w", companyID, tenantID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted company: %s\n", name)

	return nil
}

// [END jobs_v4beta1_companyservice_company_delete]