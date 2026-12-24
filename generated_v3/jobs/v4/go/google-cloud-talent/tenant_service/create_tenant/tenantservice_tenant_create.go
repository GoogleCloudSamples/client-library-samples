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

// [START jobs_v4_tenantservice_tenant_create]

import (
	"context"
	"fmt"
	"io"
	"time"

	talent "cloud.google.com/go/talent/apiv4"
	talentpb "cloud.google.com/go/talent/apiv4/talentpb"
)

// createTenant creates a new tenant for managing jobs and companies.
func createTenant(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)
	tenant := &talentpb.Tenant{
		ExternalId: fmt.Sprintf("example-tenant-%d", time.Now().UnixNano()),
	}

	client, err := talent.NewTenantClient(ctx)
	if err != nil {
		return fmt.Errorf("creating tenant client: %w", err)
	}
	defer client.Close()

	req := &talentpb.CreateTenantRequest{
		Parent: parent,
		Tenant: tenant,
	}

	resp, err := client.CreateTenant(ctx, req)
	if err != nil {
		return fmt.Errorf("creating tenant %q in project %q: %w", tenant.GetExternalId(), projectID, err)
	}

	fmt.Fprintf(w, "Created tenant: %s\n", resp.GetName())
	return nil
}

// [END jobs_v4_tenantservice_tenant_create]