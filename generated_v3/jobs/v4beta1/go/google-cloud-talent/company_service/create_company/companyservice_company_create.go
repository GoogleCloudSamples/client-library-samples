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

// [START jobs_v4beta1_companyservice_company_create]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4beta1"
	"cloud.google.com/go/talent/apiv4beta1/talentpb"
)

// createCompany creates a company in Cloud Talent Solution.
func createCompany(ctx context.Context, w io.Writer, projectID string, tenantID string) error {
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)
	company := &talentpb.Company{
		DisplayName: "Example Company",
		ExternalId:  "example-company-external-id",
	}

	client, err := talent.NewCompanyClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CompanyClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.CreateCompanyRequest{
		Parent:  parent,
		Company: company,
	}

	resp, err := client.CreateCompany(ctx, req)
	if err != nil {
		return fmt.Errorf("creating company for tenant %q in project %q: %w", tenantID, projectID, err)
	}

	fmt.Fprintf(w, "Created company: %s\n", resp.GetName())
	return nil
}

// [END jobs_v4beta1_companyservice_company_create]