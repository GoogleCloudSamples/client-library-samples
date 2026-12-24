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

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_remove_ip_override]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.recaptchaenterprise.v1.RecaptchaEnterpriseServiceClient;
import com.google.recaptchaenterprise.v1.IpOverrideData;
import com.google.recaptchaenterprise.v1.KeyName;
import com.google.recaptchaenterprise.v1.RemoveIpOverrideRequest;

public class RemoveIpOverride {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String keyId = "example-key-id";
    removeIpOverride(projectId, keyId);
  }

  public static void removeIpOverride(String projectId, String keyId) throws Exception {
    try (RecaptchaEnterpriseServiceClient client = RecaptchaEnterpriseServiceClient.create()) {
      String name = KeyName.of(projectId, keyId).toString();
      IpOverrideData ipOverrideData =
          IpOverrideData.newBuilder()
              .setOverrideType(IpOverrideData.OverrideType.ALLOW)
              .setIp("198.51.100.1")
              .build();

      RemoveIpOverrideRequest request =
          RemoveIpOverrideRequest.newBuilder()
              .setName(name)
              .setIpOverrideData(ipOverrideData)
              .build();

      client.removeIpOverride(request);
      System.out.println("Removed IP override successfully for key: " + keyId);
    } catch (ApiException e) {
      System.err.println(
          "Error: RemoveIpOverride request failed for key "
              + keyId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END recaptchaenterprise_v1_recaptchaenterpriseservice_remove_ip_override]