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

// [START discoveryengine_v1beta_userlicenseservice_userlicenses_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.discoveryengine.v1beta.ListUserLicensesRequest;
import com.google.cloud.discoveryengine.v1beta.UserLicense;
import com.google.cloud.discoveryengine.v1beta.UserLicenseServiceClient;

public class ListUserLicenses {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String userStoreId = "default_user_store";
    listUserLicenses(projectId, locationId, userStoreId);
  }

  public static void listUserLicenses(String projectId, String locationId, String userStoreId)
      throws Exception {
    try (UserLicenseServiceClient client = UserLicenseServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/userStores/%s", projectId, locationId, userStoreId);
      ListUserLicensesRequest request =
          ListUserLicensesRequest.newBuilder().setParent(parent).build();

      for (UserLicense userLicense : client.listUserLicenses(request).iterateAll()) {
        System.out.println("User license: " + userLicense.getUserPrincipal());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListUserLicenses request failed for user store %s in project %s (location: %s): %s",
              userStoreId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END discoveryengine_v1beta_userlicenseservice_userlicenses_list]