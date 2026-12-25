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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_userlicenseservice_licenseconfigsusagestats_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1beta.LicenseConfigUsageStats;
import com.google.cloud.discoveryengine.v1beta.ListLicenseConfigsUsageStatsResponse;
import com.google.cloud.discoveryengine.v1beta.UserLicenseServiceClient;

public class ListLicenseConfigsUsageStats {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String userStoreId = "example-user_store_id";
    listLicenseConfigsUsageStats(projectId, locationId, userStoreId);
  }

  public static void listLicenseConfigsUsageStats(
      String projectId, String locationId, String userStoreId) throws Exception {
    try (UserLicenseServiceClient client = UserLicenseServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/userStores/%s", projectId, locationId, userStoreId);
      ListLicenseConfigsUsageStatsResponse response =
          client.listLicenseConfigsUsageStats(parent);
      for (LicenseConfigUsageStats stats : response.getLicenseConfigUsageStatsList()) {
        System.out.printf("License config: %s%n", stats.getLicenseConfig());
      }
    } catch (ApiException e) {
      System.err.printf(
          "Error: ListLicenseConfigsUsageStats failed for user store %s in project %s and location"
              + " %s: %s%n",
          userStoreId, projectId, locationId, e.getMessage());
    }
  }
}
// [END discoveryengine_v1beta_userlicenseservice_licenseconfigsusagestats_list]