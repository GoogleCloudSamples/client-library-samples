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

// [START jobs_v4_tenantservice_tenants_list]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4"
	"cloud.google.com/go/talent/apiv4/talentpb"
	"google.golang.org/api/iterator"
)

// listTenants retrieves all tenants under the specified project.
func listTenants(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)

	client, err := talent.NewTenantClient(ctx)
	if err != nil {
		return fmt.Errorf("creating tenant client: %w", err)
	}
	defer client.Close()

	req := &talentpb.ListTenantsRequest{
		Parent: parent,
	}

	it := client.ListTenants(ctx, req)
	for {
		tenant, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing tenants for project %q: %w", projectID, err)
		}
		fmt.Fprintf(w, "Tenant name: %s\n", tenant.GetName())
		fmt.Fprintf(w, "External ID: %s\n", tenant.GetExternalId())
	}

	return nil
}

// [END jobs_v4_tenantservice_tenants_list]