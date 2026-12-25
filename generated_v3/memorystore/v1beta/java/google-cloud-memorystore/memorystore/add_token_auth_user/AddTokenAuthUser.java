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

package com.google.cloud.memorystore.v1beta;

// [START memorystore_v1beta_memorystore_add_token_auth_user]
import com.google.cloud.memorystore.v1beta.AddTokenAuthUserRequest;
import com.google.cloud.memorystore.v1beta.Instance;
import com.google.cloud.memorystore.v1beta.InstanceName;
import com.google.cloud.memorystore.v1beta.MemorystoreClient;

public class AddTokenAuthUser {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    String tokenAuthUser = "example-token-auth-user";
    addTokenAuthUser(projectId, locationId, instanceId, tokenAuthUser);
  }

  public static void addTokenAuthUser(
      String projectId, String locationId, String instanceId, String tokenAuthUser)
      throws Exception {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String instance = InstanceName.of(projectId, locationId, instanceId).toString();

      AddTokenAuthUserRequest request =
          AddTokenAuthUserRequest.newBuilder()
              .setInstance(instance)
              .setTokenAuthUser(tokenAuthUser)
              .build();

      // AddTokenAuthUser is a long-running operation; wait for it to complete.
      Instance response = client.addTokenAuthUserAsync(request).get();
      System.out.println("Added token auth user to instance: " + response.getName());
    }
  }
}
// [END memorystore_v1beta_memorystore_add_token_auth_user]