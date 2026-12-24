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

package com.google.cloud.privilegedaccessmanager.v1;

// [START privilegedaccessmanager_v1_privilegedaccessmanager_entitlements_search]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.privilegedaccessmanager.v1.PrivilegedAccessManagerClient;
import com.google.cloud.privilegedaccessmanager.v1.SearchEntitlementsRequest;

public class SearchEntitlements {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    searchEntitlements(projectId, locationId);
  }

  public static void searchEntitlements(String projectId, String locationId) throws Exception {
    try (PrivilegedAccessManagerClient client = PrivilegedAccessManagerClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      SearchEntitlementsRequest.CallerAccessType callerAccessType =
          SearchEntitlementsRequest.CallerAccessType.GRANT_REQUESTER;

      SearchEntitlementsRequest request =
          SearchEntitlementsRequest.newBuilder()
              .setParent(parent)
              .setCallerAccessType(callerAccessType)
              .build();

      for (Entitlement entitlement : client.searchEntitlements(request).iterateAll()) {
        System.out.println("Found entitlement: " + entitlement.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: SearchEntitlements request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END privilegedaccessmanager_v1_privilegedaccessmanager_entitlements_search]