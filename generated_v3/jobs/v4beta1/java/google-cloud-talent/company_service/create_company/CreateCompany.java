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

// [START jobs_v4beta1_companyservice_company_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4beta1.Company;
import com.google.cloud.talent.v4beta1.CompanyServiceClient;
import com.google.cloud.talent.v4beta1.TenantName;

public class CreateCompany {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    createCompany(projectId, tenantId);
  }

  public static void createCompany(String projectId, String tenantId) throws Exception {
    try (CompanyServiceClient client = CompanyServiceClient.create()) {
      String parent = TenantName.of(projectId, tenantId).toString();
      Company company =
          Company.newBuilder()
              .setDisplayName("Sample Company")
              .setExternalId("company_123")
              .build();

      Company createdCompany = client.createCompany(parent, company);
      System.out.println("Created company: " + createdCompany.getName());
      System.out.println("Display name: " + createdCompany.getDisplayName());
      System.out.println("External ID: " + createdCompany.getExternalId());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateCompany request failed for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_companyservice_company_create]