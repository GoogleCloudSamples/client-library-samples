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

package com.google.cloud.retail.v2;

// [START retail_v2_catalogservice_set_default_branch]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.CatalogName;
import com.google.cloud.retail.v2.CatalogServiceClient;
import com.google.cloud.retail.v2.SetDefaultBranchRequest;

public class SetDefaultBranch {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    String branchId = "0";
    setDefaultBranch(projectId, locationId, catalogId, branchId);
  }

  public static void setDefaultBranch(
      String projectId, String locationId, String catalogId, String branchId) throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String catalog = CatalogName.of(projectId, locationId, catalogId).toString();

      SetDefaultBranchRequest request =
          SetDefaultBranchRequest.newBuilder()
              .setCatalog(catalog)
              .setBranchId(branchId)
              .build();

      client.setDefaultBranch(request);
      System.out.println("Default branch set successfully: " + branchId);
    } catch (ApiException e) {
      System.err.println(
          "Error: SetDefaultBranch request failed for catalog "
              + catalogId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_catalogservice_set_default_branch]