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

package com.google.cloud.shell.v1;

// [START cloudshell_v1_cloudshellservice_remove_public_key]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.shell.v1.CloudShellServiceClient;
import com.google.cloud.shell.v1.EnvironmentName;
import com.google.cloud.shell.v1.RemovePublicKeyRequest;
import com.google.cloud.shell.v1.RemovePublicKeyResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RemovePublicKey {

  public static void main(String[] args) throws Exception {
    String userId = "example-user_id";
    String environmentId = "example-environment_id";
    String key = "example-key";
    removePublicKey(userId, environmentId, key);
  }

  public static void removePublicKey(String userId, String environmentId, String key)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (CloudShellServiceClient client = CloudShellServiceClient.create()) {
      String environment = EnvironmentName.of(userId, environmentId).toString();
      RemovePublicKeyRequest request =
          RemovePublicKeyRequest.newBuilder()
              .setEnvironment(environment)
              .setKey(key)
              .build();

      // RemovePublicKey initiates a long-running operation. Wait for it to complete.
      RemovePublicKeyResponse response = client.removePublicKeyAsync(request).get();
      System.out.println("Removed public key from environment: " + environment);
    } catch (ApiException e) {
      System.err.println(
          "Error: RemovePublicKey request failed for user "
              + userId
              + " in environment "
              + environmentId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudshell_v1_cloudshellservice_remove_public_key]