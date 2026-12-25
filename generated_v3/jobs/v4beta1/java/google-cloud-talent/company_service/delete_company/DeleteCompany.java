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

// [START jobs_v4beta1_companyservice_company_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.talent.v4beta1.CompanyName;
import com.google.cloud.talent.v4beta1.CompanyServiceClient;
import java.io.IOException;

public class DeleteCompany {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String tenantId = "example-tenant-id";
    String companyId = "example-company-id";
    deleteCompany(projectId, tenantId, companyId);
  }

  public static void deleteCompany(String projectId, String tenantId, String companyId)
      throws Exception {
    try (CompanyServiceClient client = CompanyServiceClient.create()) {
      // Format the company resource name as projects/{project}/tenants/{tenant}/companies/{company}
      String name =
          CompanyName.ofProjectTenantCompanyName(projectId, tenantId, companyId).toString();

      client.deleteCompany(name);
      System.out.println("Deleted company: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteCompany request failed for company "
              + companyId
              + " under tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_companyservice_company_delete]