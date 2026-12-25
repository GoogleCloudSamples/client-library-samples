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

// [START jobs_v4_companyservice_company_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4.Company;
import com.google.cloud.talent.v4.CompanyName;
import com.google.cloud.talent.v4.CompanyServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateCompany {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    String companyId = "example-company_id";
    updateCompany(projectId, tenantId, companyId);
  }

  public static void updateCompany(String projectId, String tenantId, String companyId)
      throws Exception {
    try (CompanyServiceClient client = CompanyServiceClient.create()) {
      // Construct the target company resource name and updated fields
      Company company =
          Company.newBuilder()
              .setName(CompanyName.of(projectId, tenantId, companyId).toString())
              .setDisplayName("Example Updated Company")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Company response = client.updateCompany(company, updateMask);
      System.out.println("Updated company: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateCompany request failed for company "
              + companyId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4_companyservice_company_update]