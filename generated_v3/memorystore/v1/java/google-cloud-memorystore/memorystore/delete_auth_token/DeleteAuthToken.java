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

// [START memorystore_v1_memorystore_authtoken_delete]
import com.google.cloud.memorystore.v1.DeleteAuthTokenRequest;
import com.google.cloud.memorystore.v1.MemorystoreClient;
import java.util.concurrent.TimeUnit;

public class DeleteAuthToken {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    String tokenAuthUserId = "example-token-auth-user-id";
    String authTokenId = "example-auth-token-id";
    deleteAuthToken(projectId, locationId, instanceId, tokenAuthUserId, authTokenId);
  }

  /** Deletes an auth token for a token-based auth user on a Memorystore instance. */
  public static void deleteAuthToken(
      String projectId,
      String locationId,
      String instanceId,
      String tokenAuthUserId,
      String authTokenId)
      throws Exception {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/instances/%s/tokenAuthUsers/%s/authTokens/%s",
              projectId, locationId, instanceId, tokenAuthUserId, authTokenId);

      DeleteAuthTokenRequest request =
          DeleteAuthTokenRequest.newBuilder().setName(name).build();

      // Wait for the long-running operation to complete.
      client.deleteAuthTokenAsync(request).get(5, TimeUnit.MINUTES);
      System.out.printf("Deleted auth token: %s%n", name);
    }
  }
}
// [END memorystore_v1_memorystore_authtoken_delete]