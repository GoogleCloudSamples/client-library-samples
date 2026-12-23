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

// [START retail_v2_catalogservice_defaultbranch_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2.CatalogName;
import com.google.cloud.retail.v2.CatalogServiceClient;
import com.google.cloud.retail.v2.GetDefaultBranchRequest;
import com.google.cloud.retail.v2.GetDefaultBranchResponse;
import java.io.IOException;

public class GetDefaultBranch {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    // Retail catalog operations generally require the location to be 'global'.
    String locationId = "global";
    // The ID of an existing catalog, typically 'default_catalog'.
    String catalogId = "default_catalog";
    getDefaultBranch(projectId, locationId, catalogId);
  }

  public static void getDefaultBranch(String projectId, String locationId, String catalogId)
      throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      CatalogName catalogName = CatalogName.of(projectId, locationId, catalogId);

      GetDefaultBranchRequest request =
          GetDefaultBranchRequest.newBuilder().setCatalog(catalogName.toString()).build();

      GetDefaultBranchResponse response = client.getDefaultBranch(request);

      System.out.println("Default branch: " + response.getBranch());
      System.out.println("Set time: " + response.getSetTime());
      System.out.println("Note: " + response.getNote());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the catalog exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetDefaultBranch request failed for catalog "
              + catalogId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create CatalogServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2_catalogservice_defaultbranch_get]