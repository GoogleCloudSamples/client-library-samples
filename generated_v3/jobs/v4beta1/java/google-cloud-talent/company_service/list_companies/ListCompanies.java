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

// [START jobs_v4beta1_companyservice_companies_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.talent.v4beta1.Company;
import com.google.cloud.talent.v4beta1.CompanyServiceClient;
import com.google.cloud.talent.v4beta1.ListCompaniesRequest;
import com.google.cloud.talent.v4beta1.TenantName;
import java.io.IOException;

public class ListCompanies {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    listCompanies(projectId, tenantId);
  }

  public static void listCompanies(String projectId, String tenantId) throws Exception {
    try (CompanyServiceClient client = CompanyServiceClient.create()) {
      String parent = TenantName.of(projectId, tenantId).toString();
      ListCompaniesRequest request =
          ListCompaniesRequest.newBuilder()
              .setParent(parent)
              .build();

      for (Company company : client.listCompanies(request).iterateAll()) {
        System.out.println("Company name: " + company.getName());
        System.out.println("Display name: " + company.getDisplayName());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the tenant exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ListCompanies request failed for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create CompanyServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_companyservice_companies_list]