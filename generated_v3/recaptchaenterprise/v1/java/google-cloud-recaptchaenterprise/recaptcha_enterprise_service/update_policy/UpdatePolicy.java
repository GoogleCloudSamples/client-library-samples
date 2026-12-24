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

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_policy_update]
import com.google.cloud.recaptchaenterprise.v1.RecaptchaEnterpriseServiceClient;
import com.google.protobuf.FieldMask;
import com.google.recaptchaenterprise.v1.ClientSettings;
import com.google.recaptchaenterprise.v1.Policy;
import java.io.IOException;

public class UpdatePolicy {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String keyId = "example-key-id";
    updatePolicy(projectId, keyId);
  }

  public static void updatePolicy(String projectId, String keyId) throws IOException {
    // Initialize the client that sends requests. The client can be reused across multiple requests.
    try (RecaptchaEnterpriseServiceClient client = RecaptchaEnterpriseServiceClient.create()) {
      Policy policy =
          Policy.newBuilder()
              .setName(String.format("projects/%s/keys/%s/policy", projectId, keyId))
              .setClientSettings(
                  ClientSettings.newBuilder().setAllowAllDomains(true).build())
              .build();
      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("client_settings.allow_all_domains").build();

      Policy response = client.updatePolicy(policy, updateMask);
      System.out.println("Updated policy: " + response.getName());
    }
  }
}
// [END recaptchaenterprise_v1_recaptchaenterpriseservice_policy_update]