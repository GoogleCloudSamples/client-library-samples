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

package com.google.cloud.memorystore.v1;

// [START memorystore_v1_memorystore_add_token_auth_user]
import com.google.cloud.memorystore.v1.AddTokenAuthUserRequest;
import com.google.cloud.memorystore.v1.Instance;
import com.google.cloud.memorystore.v1.InstanceName;
import com.google.cloud.memorystore.v1.MemorystoreClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class AddTokenAuthUser {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    String tokenAuthUser = "example-token-auth-user";
    addTokenAuthUser(projectId, locationId, instanceId, tokenAuthUser);
  }

  public static void addTokenAuthUser(
      String projectId, String locationId, String instanceId, String tokenAuthUser)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String instance = InstanceName.of(projectId, locationId, instanceId).toString();

      AddTokenAuthUserRequest request =
          AddTokenAuthUserRequest.newBuilder()
              .setInstance(instance)
              .setTokenAuthUser(tokenAuthUser)
              .build();

      // Long-running operations require waiting for completion.
      Instance response = client.addTokenAuthUserAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Added token auth user to instance: " + response.getName());
    }
  }
}
// [END memorystore_v1_memorystore_add_token_auth_user]