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

package com.google.api.apikeys.v2;

// [START apikeys_v2_apikeys_key_get]
import com.google.api.apikeys.v2.ApiKeysClient;
import com.google.api.apikeys.v2.GetKeyRequest;
import com.google.api.apikeys.v2.Key;
import java.time.Instant;

public class GetKey {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String keyId = "example-key-id";
    getKey(projectId, locationId, keyId);
  }

  /** Retrieves metadata for an API key. */
  public static void getKey(String projectId, String locationId, String keyId) throws Exception {
    try (ApiKeysClient client = ApiKeysClient.create()) {
      String name = String.format("projects/%s/locations/%s/keys/%s", projectId, locationId, keyId);

      GetKeyRequest request = GetKeyRequest.newBuilder()
          .setName(name)
          .build();

      Key response = client.getKey(request);

      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Creation Date: " + Instant.ofEpochSecond(
          response.getCreateTime().getSeconds(), response.getCreateTime().getNanos()));
      System.out.println("UID: " + response.getUid());
    }
  }
}
// [END apikeys_v2_apikeys_key_get]