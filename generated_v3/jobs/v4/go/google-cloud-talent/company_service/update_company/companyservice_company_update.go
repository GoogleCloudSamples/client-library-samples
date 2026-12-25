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

// [START jobs_v4_companyservice_company_update]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4"
	"cloud.google.com/go/talent/apiv4/talentpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateCompany updates the display name of an existing company.
func updateCompany(ctx context.Context, w io.Writer, projectID string, tenantID string, companyID string) error {
	company := &talentpb.Company{
		Name:        fmt.Sprintf("projects/%s/tenants/%s/companies/%s", projectID, tenantID, companyID),
		DisplayName: "Updated Example Company LLC",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := talent.NewCompanyClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CompanyClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.UpdateCompanyRequest{
		Company:    company,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateCompany(ctx, req)
	if err != nil {
		return fmt.Errorf("updating company %q for tenant %q in project %q: %w", companyID, tenantID, projectID, err)
	}

	fmt.Fprintf(w, "Updated company: %s\n", resp.GetName())

	return nil
}

// [END jobs_v4_companyservice_company_update]