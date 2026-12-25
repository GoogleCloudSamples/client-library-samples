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

// [START jobs_v4beta1_tenantservice_tenants_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4beta1"
	"cloud.google.com/go/talent/apiv4beta1/talentpb"
	"google.golang.org/api/iterator"
)

// listTenants retrieves all tenants associated with the specified project.
func listTenants(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)

	client, err := talent.NewTenantClient(ctx)
	if err != nil {
		return fmt.Errorf("creating TenantClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.ListTenantsRequest{
		Parent: parent,
	}

	it := client.ListTenants(ctx, req)
	for {
		resp, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing tenants in project %q: %w", projectID, err)
		}

		fmt.Fprintf(w, "Tenant: %s\n", resp.GetName())
		fmt.Fprintf(w, "External ID: %s\n", resp.GetExternalId())
	}

	return nil
}

// [END jobs_v4beta1_tenantservice_tenants_list]