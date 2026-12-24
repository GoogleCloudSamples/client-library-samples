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

// [START memorystore_v1_memorystore_tokenauthuser_delete]
import com.google.cloud.memorystore.v1.DeleteTokenAuthUserRequest;
import com.google.cloud.memorystore.v1.MemorystoreClient;

public class DeleteTokenAuthUser {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String instanceId = "example-instance-id";
    String tokenAuthUserId = "example-token-auth-user-id";
    deleteTokenAuthUser(projectId, locationId, instanceId, tokenAuthUserId);
  }

  /** Deletes a token auth user from a Memorystore for Valkey instance. */
  public static void deleteTokenAuthUser(
      String projectId, String locationId, String instanceId, String tokenAuthUserId)
      throws Exception {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/instances/%s/tokenAuthUsers/%s",
              projectId, locationId, instanceId, tokenAuthUserId);

      DeleteTokenAuthUserRequest request =
          DeleteTokenAuthUserRequest.newBuilder().setName(name).build();

      client.deleteTokenAuthUserAsync(request).get();
      System.out.println("Deleted token auth user: " + name);
    }
  }
}
// [END memorystore_v1_memorystore_tokenauthuser_delete]