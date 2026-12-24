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

// [START jobs_v4_companyservice_companies_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4"
	"cloud.google.com/go/talent/apiv4/talentpb"
	"google.golang.org/api/iterator"
)

// listCompanies retrieves companies associated with a specific tenant.
func listCompanies(ctx context.Context, w io.Writer, projectID string, tenantID string) error {
	parent := fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID)

	client, err := talent.NewCompanyClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CompanyClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.ListCompaniesRequest{
		Parent: parent,
	}

	it := client.ListCompanies(ctx, req)
	for {
		company, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing companies for tenant %q in project %q: %w", tenantID, projectID, err)
		}

		fmt.Fprintf(w, "Company name: %s\n", company.GetName())
		fmt.Fprintf(w, "Display name: %s\n", company.GetDisplayName())
	}

	return nil
}

// [END jobs_v4_companyservice_companies_list]