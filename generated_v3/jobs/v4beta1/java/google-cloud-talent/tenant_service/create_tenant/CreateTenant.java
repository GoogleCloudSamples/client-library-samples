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

package com.google.cloud.talent.v4beta1;

// [START jobs_v4beta1_tenantservice_tenant_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4beta1.Tenant;
import com.google.cloud.talent.v4beta1.TenantServiceClient;

public class CreateTenant {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    createTenant(projectId);
  }

  public static void createTenant(String projectId) throws Exception {
    try (TenantServiceClient client = TenantServiceClient.create()) {
      String parent = "projects/" + projectId;
      Tenant tenant =
          Tenant.newBuilder()
              .setExternalId("example-tenant-123")
              .setUsageType(Tenant.DataUsageType.ISOLATED)
              .build();

      Tenant response = client.createTenant(parent, tenant);
      System.out.println("Created tenant: " + response.getName());
      System.out.println("External ID: " + response.getExternalId());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Check that the ID is unique and not already in use: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateTenant request failed for tenant example-tenant-123 in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_tenantservice_tenant_create]