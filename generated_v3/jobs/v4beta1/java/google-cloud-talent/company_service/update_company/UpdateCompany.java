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

// [START jobs_v4beta1_companyservice_company_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.talent.v4beta1.Company;
import com.google.cloud.talent.v4beta1.CompanyName;
import com.google.cloud.talent.v4beta1.CompanyServiceClient;
import com.google.cloud.talent.v4beta1.UpdateCompanyRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateCompany {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String tenantId = "example-tenant-id";
    String companyId = "example-company-id";
    updateCompany(projectId, tenantId, companyId);
  }

  public static void updateCompany(String projectId, String tenantId, String companyId)
      throws Exception {
    try (CompanyServiceClient client = CompanyServiceClient.create()) {
      Company company =
          Company.newBuilder()
              .setName(
                  CompanyName.ofProjectTenantCompanyName(projectId, tenantId, companyId)
                      .toString())
              .setDisplayName("Updated Example Company LLC")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();
      UpdateCompanyRequest request =
          UpdateCompanyRequest.newBuilder()
              .setCompany(company)
              .setUpdateMask(updateMask)
              .build();

      Company response = client.updateCompany(request);
      System.out.println("Updated company: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the company and tenant exist and the IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateCompany request failed for company %s in tenant %s and project %s: %s",
              companyId, tenantId, projectId, e.getMessage()));
    }
  }
}
// [END jobs_v4beta1_companyservice_company_update]