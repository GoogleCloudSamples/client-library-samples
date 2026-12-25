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

// [START discoveryengine_v1beta_userstoreservice_userstore_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1beta.UserStore;
import com.google.cloud.discoveryengine.v1beta.UserStoreServiceClient;
import com.google.protobuf.FieldMask;

public class UpdateUserStore {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String userStoreId = "default_user_store";
    updateUserStore(projectId, locationId, userStoreId);
  }

  public static void updateUserStore(String projectId, String locationId, String userStoreId)
      throws Exception {
    try (UserStoreServiceClient client = UserStoreServiceClient.create()) {
      UserStore userStore =
          UserStore.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/userStores/%s",
                      projectId, locationId, userStoreId))
              .setDisplayName("Updated User Store")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      UserStore response = client.updateUserStore(userStore, updateMask);
      System.out.println("Updated user store: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateUserStore request failed for user store %s in project %s and location %s: %s",
              userStoreId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END discoveryengine_v1beta_userstoreservice_userstore_update]