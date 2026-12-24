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

// [START jobs_v4_tenantservice_tenant_update]

import (
	"context"
	"fmt"
	"io"

	talent "cloud.google.com/go/talent/apiv4"
	"cloud.google.com/go/talent/apiv4/talentpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// Use the UpdateTenant method.
func updateTenant(ctx context.Context, w io.Writer, projectID string, tenantID string) error {
	tenant := &talentpb.Tenant{
		Name:       fmt.Sprintf("projects/%s/tenants/%s", projectID, tenantID),
		ExternalId: "example-updated-external-id",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"external_id"},
	}

	client, err := talent.NewTenantClient(ctx)
	if err != nil {
		return fmt.Errorf("creating TenantClient: %w", err)
	}
	defer client.Close()

	req := &talentpb.UpdateTenantRequest{
		Tenant:     tenant,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateTenant(ctx, req)
	if err != nil {
		return fmt.Errorf("updating tenant %q in project %q: %w", tenantID, projectID, err)
	}

	fmt.Fprintf(w, "Updated tenant: %s\n", resp.GetName())
	return nil
}

// [END jobs_v4_tenantservice_tenant_update]