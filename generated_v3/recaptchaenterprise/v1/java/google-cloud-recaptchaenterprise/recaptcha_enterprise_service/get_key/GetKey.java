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

package com.google.cloud.recaptchaenterprise.v1;

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_key_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.recaptchaenterprise.v1.RecaptchaEnterpriseServiceClient;
import com.google.recaptchaenterprise.v1.GetKeyRequest;
import com.google.recaptchaenterprise.v1.Key;
import java.io.IOException;

public class GetKey {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String keyId = "example-key-id";
    getKey(projectId, keyId);
  }

  public static void getKey(String projectId, String keyId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (RecaptchaEnterpriseServiceClient client = RecaptchaEnterpriseServiceClient.create()) {
      String name = String.format("projects/%s/keys/%s", projectId, keyId);
      GetKeyRequest request = GetKeyRequest.newBuilder().setName(name).build();

      Key response = client.getKey(request);
      System.out.println("Retrieved key: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetKey request failed for key "
              + keyId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END recaptchaenterprise_v1_recaptchaenterpriseservice_key_get]