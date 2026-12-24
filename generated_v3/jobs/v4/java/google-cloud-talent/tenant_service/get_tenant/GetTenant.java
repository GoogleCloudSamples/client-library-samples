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

package com.google.cloud.talent.v4;

// [START jobs_v4_tenantservice_tenant_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4.Tenant;
import com.google.cloud.talent.v4.TenantName;
import com.google.cloud.talent.v4.TenantServiceClient;
import java.io.IOException;

public class GetTenant {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    getTenant(projectId, tenantId);
  }

  public static void getTenant(String projectId, String tenantId) throws Exception {
    try (TenantServiceClient client = TenantServiceClient.create()) {
      String name = TenantName.of(projectId, tenantId).toString();
      Tenant response = client.getTenant(name);
      System.out.println("Tenant name: " + response.getName());
      System.out.println("External ID: " + response.getExternalId());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetTenant request failed for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4_tenantservice_tenant_get]