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

// [START discoveryengine_v1beta_userstoreservice_userstore_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.discoveryengine.v1beta.UserStore;
import com.google.cloud.discoveryengine.v1beta.UserStoreName;
import com.google.cloud.discoveryengine.v1beta.UserStoreServiceClient;

public class GetUserStore {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String userStoreId = "default_user_store";
    getUserStore(projectId, locationId, userStoreId);
  }

  public static void getUserStore(String projectId, String locationId, String userStoreId)
      throws Exception {
    // Initialize client that will be closed when the try-with-resources block exits.
    try (UserStoreServiceClient client = UserStoreServiceClient.create()) {
      String name = UserStoreName.of(projectId, locationId, userStoreId).toString();

      UserStore response = client.getUserStore(name);

      System.out.println("User store name: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the user store exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetUserStore request failed for user store %s in project %s and location %s: %s",
              userStoreId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END discoveryengine_v1beta_userstoreservice_userstore_get]