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

// [START memorystore_v1_memorystore_tokenauthuser_get]
import com.google.cloud.memorystore.v1.MemorystoreClient;
import com.google.cloud.memorystore.v1.TokenAuthUser;
import java.io.IOException;

public class GetTokenAuthUser {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String instanceId = "example-instance-id";
    String tokenAuthUserId = "example-token-auth-user-id";
    getTokenAuthUser(projectId, locationId, instanceId, tokenAuthUserId);
  }

  public static void getTokenAuthUser(
      String projectId, String locationId, String instanceId, String tokenAuthUserId)
      throws IOException {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/instances/%s/tokenAuthUsers/%s",
              projectId, locationId, instanceId, tokenAuthUserId);

      TokenAuthUser tokenAuthUser = client.getTokenAuthUser(name);
      System.out.println("Retrieved token auth user: " + tokenAuthUser.getName());
    }
  }
}
// [END memorystore_v1_memorystore_tokenauthuser_get]