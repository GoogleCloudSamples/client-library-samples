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

// [START jobs_v4_companyservice_company_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.talent.v4.Company;
import com.google.cloud.talent.v4.CompanyName;
import com.google.cloud.talent.v4.CompanyServiceClient;
import java.io.IOException;

public class GetCompany {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String tenantId = "example-tenant-id";
    String companyId = "example-company-id";
    getCompany(projectId, tenantId, companyId);
  }

  public static void getCompany(String projectId, String tenantId, String companyId)
      throws Exception {
    try (CompanyServiceClient client = CompanyServiceClient.create()) {
      String name = CompanyName.of(projectId, tenantId, companyId).toString();

      Company company = client.getCompany(name);
      System.out.println("Company Name: " + company.getName());
      System.out.println("Display Name: " + company.getDisplayName());
      System.out.println("External ID: " + company.getExternalId());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetCompany request failed for company "
              + companyId
              + " in tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4_companyservice_company_get]