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

// [START jobs_v4_tenantservice_tenants_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.talent.v4.ListTenantsRequest;
import com.google.cloud.talent.v4.ProjectName;
import com.google.cloud.talent.v4.Tenant;
import com.google.cloud.talent.v4.TenantServiceClient;

public class ListTenants {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listTenants(projectId);
  }

  public static void listTenants(String projectId) throws Exception {
    try (TenantServiceClient client = TenantServiceClient.create()) {
      String parent = ProjectName.of(projectId).toString();
      ListTenantsRequest request = ListTenantsRequest.newBuilder().setParent(parent).build();

      for (Tenant tenant : client.listTenants(request).iterateAll()) {
        System.out.println("Tenant name: " + tenant.getName());
        System.out.println("External ID: " + tenant.getExternalId());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the project exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ListTenants request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END jobs_v4_tenantservice_tenants_list]