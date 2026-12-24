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

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_add_ip_override]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.recaptchaenterprise.v1.RecaptchaEnterpriseServiceClient;
import com.google.recaptchaenterprise.v1.AddIpOverrideRequest;
import com.google.recaptchaenterprise.v1.AddIpOverrideResponse;
import com.google.recaptchaenterprise.v1.IpOverrideData;
import com.google.recaptchaenterprise.v1.KeyName;
import java.io.IOException;

public class AddIpOverride {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String keyId = "example-key_id";
    addIpOverride(projectId, keyId);
  }

  public static void addIpOverride(String projectId, String keyId) throws Exception {
    try (RecaptchaEnterpriseServiceClient client = RecaptchaEnterpriseServiceClient.create()) {
      // Build the resource path for the existing key
      String name = KeyName.of(projectId, keyId).toString();

      // Configure the IP override rule
      IpOverrideData ipOverrideData =
          IpOverrideData.newBuilder()
              .setIp("198.51.100.1")
              .setOverrideType(IpOverrideData.OverrideType.ALLOW)
              .build();

      AddIpOverrideRequest request =
          AddIpOverrideRequest.newBuilder()
              .setName(name)
              .setIpOverrideData(ipOverrideData)
              .build();

      AddIpOverrideResponse response = client.addIpOverride(request);
      System.out.println("IP override added successfully for key: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: AddIpOverride failed for key "
              + keyId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create RecaptchaEnterpriseServiceClient: " + e.getMessage());
    }
  }
}
// [END recaptchaenterprise_v1_recaptchaenterpriseservice_add_ip_override]